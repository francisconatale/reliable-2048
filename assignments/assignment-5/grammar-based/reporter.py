from collections import Counter
from dataclasses import dataclass
from enum import StrEnum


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


def _format_board_preview(board: str, max_items: int = 2) -> str:
    items = board.split(",")
    if len(items) <= max_items:
        return board
    return f"{', '.join(item.strip() for item in items[:max_items])}, ..."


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
    def non_passing(self) -> list[ExecutionResult]:
        return [r for r in self.results if r.status != Status.PASS]

    def summary(self) -> str:
        return (
            "=== Execution Summary ===\n"
            f"Total runs: {self.total}\n"
            f"Pass:       {len(self.passes)}\n"
            f"Fail:       {len(self.fails)}\n"
            f"Unresolved: {len(self.unresolved)}"
        )

    def dump_errors(self) -> str:
        if not self.non_passing:
            return "No errors recorded."

        error_counts = Counter(
            (entry.status.upper(), entry.error_message or f"Exit code {entry.returncode}")
            for entry in self.non_passing
        )

        lines = ["=== Error Summary ==="]
        for (status, message), count in error_counts.most_common():
            lines.append(f"- [{status}] {message} (x{count})")

        lines.append("")
        lines.append("=== Error Log Dump ===")
        for entry in self.non_passing:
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

    def dump_report(self) -> str:
        report: list[str] = []
        if self.non_passing:
            report.append(self.dump_errors())
            report.append("")
        report.append(self.summary())
        return "\n".join(report)
