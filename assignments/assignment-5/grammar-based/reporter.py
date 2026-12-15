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

        lines = ["=== Error Log Dump ==="]
        for entry in self.non_passing:
            lines.append(f"--- Run #{entry.index} [{entry.status.upper()}] ---")
            lines.append(f"Size: {entry.size}")
            lines.append(f"Board: {entry.board}")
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
        report = [self.summary()]
        if self.non_passing:
            report.append("")
            report.append(self.dump_errors())
        return "\n".join(report)
