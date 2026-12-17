from collections import Counter
from dataclasses import dataclass
from enum import StrEnum
import re


class Status(StrEnum):
    PASS = "pass"
    FAIL = "fail"
    UNRESOLVED = "unresolved"


@dataclass
class ExecutionResult:
    index: int
    size: str
    board: str
    status: Status
    returncode: int | None = None
    stdout: str = ""
    stderr: str = ""
    error_message: str | None = None
    # Play phase (only set when the board was accepted and then played)
    play_status: Status | None = None
    moves: str = ""
    play_returncode: int | None = None
    play_stdout: str = ""
    play_stderr: str = ""
    play_error_message: str | None = None

    @property
    def play_failed(self) -> bool:
        return self.play_status in (Status.FAIL, Status.UNRESOLVED)

    @property
    def rejected_by_parser(self) -> bool:
        """Board refused by input validation (IllegalArgumentException thrown by
        BoardParser / Cell): an expected outcome for mutated boards, not a bug."""
        return self.status == Status.FAIL and _is_parser_rejection(self.stderr)


def _is_parser_rejection(stderr: str) -> bool:
    for line in stderr.splitlines():
        if line.startswith("Exception in thread"):
            return (
                "java.lang.IllegalArgumentException" in line
                and ("at ar.utils.BoardParser" in stderr or "at ar.edu.unrc.game2048.model.Cell" in stderr)
            )
    return False


def _first_exception_line(stderr: str) -> str | None:
    for line in stderr.splitlines():
        if line.startswith("Exception in thread"):
            # "Exception in thread "main" java.lang.X: msg" -> "java.lang.X: msg"
            text = line.split('" ', 1)[-1]
            return re.sub(r"(?<=Got )\d+|(?<=: )\d+$", "N", text)
    return None


def _format_board_preview(board: str, max_items: int = 2) -> str:
    items = board.split(",")
    if len(items) <= max_items:
        return board
    return f"{', '.join(item.strip() for item in items[:max_items])}, ..."


def _error_key(entry: ExecutionResult) -> tuple[str, str]:
    if entry.status == Status.PASS:  # board accepted, failed while playing
        message = entry.play_error_message or f"Exit code {entry.play_returncode}"
        return (f"PLAY {entry.play_status.upper()}", message)
    label = "REJECTED" if entry.rejected_by_parser else entry.status.upper()
    message = (
        entry.error_message
        or _first_exception_line(entry.stderr)
        or f"Exit code {entry.returncode}"
    )
    return (label, message)


def _dump_play_failure(entry: ExecutionResult) -> list[str]:
    lines = [f"--- Run #{entry.index} [PLAY {entry.play_status.upper()}] ---"]
    lines.append(f"Board: {_format_board_preview(entry.board)}")
    lines.append(f"Moves: {' '.join(entry.moves.split())}")
    if entry.play_returncode is not None:
        lines.append(f"Exit code: {entry.play_returncode}")
    if entry.play_error_message:
        lines.append(f"Error: {entry.play_error_message}")
    if entry.play_stderr:
        lines.append(f"Stderr:\n{entry.play_stderr.strip()}")
    if entry.play_stdout:
        lines.append(f"Stdout (tail):\n{entry.play_stdout.strip()[-600:]}")
    return lines


class ExecutionReporter:
    def __init__(self) -> None:
        self.results: list[ExecutionResult] = []

    def record(self, result: ExecutionResult) -> None:
        self.results.append(result)

    @property
    def total(self) -> int:
        return len(self.results)

    @property
    def passes(self) -> list[ExecutionResult]:
        return [r for r in self.results if r.status == Status.PASS]

    @property
    def fails(self) -> list[ExecutionResult]:
        return [r for r in self.results if r.status == Status.FAIL]

    @property
    def unresolved(self) -> list[ExecutionResult]:
        return [r for r in self.results if r.status == Status.UNRESOLVED]

    @property
    def played(self) -> list[ExecutionResult]:
        return [r for r in self.results if r.play_status is not None]

    @property
    def play_passes(self) -> list[ExecutionResult]:
        return [r for r in self.played if r.play_status == Status.PASS]

    @property
    def play_fails(self) -> list[ExecutionResult]:
        return [r for r in self.played if r.play_status == Status.FAIL]

    @property
    def play_unresolved(self) -> list[ExecutionResult]:
        return [r for r in self.played if r.play_status == Status.UNRESOLVED]

    @property
    def rejections(self) -> list[ExecutionResult]:
        """Boards rejected by the parser (expected failures of invalid inputs)."""
        return [r for r in self.results if r.rejected_by_parser]

    @property
    def unexpected_fails(self) -> list[ExecutionResult]:
        return [r for r in self.fails if not r.rejected_by_parser]

    @property
    def non_passing(self) -> list[ExecutionResult]:
        return [
            r for r in self.results if r.status != Status.PASS or r.play_failed
        ]

    def summary(self) -> str:
        text = (
            "=== Execution Summary ===\n"
            f"Total runs: {self.total}\n"
            f"Pass:       {len(self.passes)}\n"
            f"Fail:       {len(self.fails)}\n"
            f"  - rejected by parser (expected): {len(self.rejections)}\n"
            f"  - unexpected:                    {len(self.unexpected_fails)}\n"
            f"Unresolved: {len(self.unresolved)}"
        )
        if self.played:
            text += (
                "\n\n=== Play Summary (valid boards played with the fuzzer) ===\n"
                f"Games played: {len(self.played)}\n"
                f"Pass:         {len(self.play_passes)}\n"
                f"Fail:         {len(self.play_fails)}\n"
                f"Unresolved:   {len(self.play_unresolved)}"
            )
        return text

    def dump_errors(self, show_rejections: bool = False) -> str:
        if not self.non_passing:
            return "No errors recorded."

        error_counts = Counter(_error_key(entry) for entry in self.non_passing)
        detailed = [
            e for e in self.non_passing if show_rejections or not e.rejected_by_parser
        ]

        lines = ["=== Error Summary ==="]
        for (status, message), count in error_counts.most_common():
            lines.append(f"- [{status}] {message} (x{count})")

        lines.append("")
        if len(detailed) < len(self.non_passing):
            lines.append(
                f"({len(self.non_passing) - len(detailed)} expected parser rejections "
                "omitted from the log; use --show-rejections to list them)"
            )
            lines.append("")
        if detailed:
            lines.append("=== Error Log Dump ===")
        for entry in detailed:
            if entry.status == Status.PASS:
                lines.extend(_dump_play_failure(entry))
                continue
            lines.append(f"--- Run #{entry.index} [{entry.status.upper()}] ---")
            lines.append(f"Board: {_format_board_preview(entry.board)}")
            if entry.returncode is not None:
                lines.append(f"Exit code: {entry.returncode}")
            if entry.error_message:
                lines.append(f"Error: {entry.error_message}")
            if entry.stderr:
                lines.append(f"Stderr:\n{entry.stderr.strip()}")
            if entry.stdout:
                lines.append(f"Stdout:\n{entry.stdout.strip()}")
        return "\n".join(lines)

    def dump_report(self, show_rejections: bool = False) -> str:
        report: list[str] = []
        if self.non_passing:
            report.append(self.dump_errors(show_rejections))
            report.append("")
        report.append(self.summary())
        return "\n".join(report)
