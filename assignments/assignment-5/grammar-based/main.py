import subprocess
import sys
from pathlib import Path

from generator import GrammarGenerator
from grammar import GRAMMAR, START_SYMBOL
from mutator import Mutator
from reporter import ExecutionReporter, ExecutionResult, Status

CLASSES = Path(__file__).resolve().parents[3] / "target" / "classes"
DEFAULT_TIMEOUT: float = 10.0
UNRESOLVED_STDERR_MARKERS = (
    "Could not find or load main class",
    "NoClassDefFoundError",
    "UnsupportedClassVersionError",
)


def main(
    n: int, verbose: bool = True, timeout: float = DEFAULT_TIMEOUT
) -> ExecutionReporter:
    generator = GrammarGenerator(GRAMMAR)
    reporter = ExecutionReporter()
    mutator = Mutator()

    for i in range(1, n + 1):
        generated = generator.generate(START_SYMBOL)
        size_str, raw_board = generated.split(" ", 1)
        size = int(size_str)
        cells = [int(x) for x in raw_board.split(",") if x.strip()]
        mutated_cells = mutator.mutate(size, cells)
        board = ",".join(str(x) for x in mutated_cells)

        try:
            proc = run_java(board, timeout=timeout)
            status = _classify_process(proc)
            result = ExecutionResult(
                index=i,
                size=size_str,
                board=board,
                status=status,
                returncode=proc.returncode,
                stdout=proc.stdout,
                stderr=proc.stderr,
            )
        except (subprocess.TimeoutExpired, subprocess.SubprocessError, OSError) as exc:
            result = ExecutionResult(
                index=i,
                size=size_str,
                board=board,
                status=Status.UNRESOLVED,
                error_message=str(exc),
            )

        reporter.record(result)

        if verbose:
            print(f"[{i}/{n}] Size: {size_str} -> {result.status.upper()}", flush=True)

    return reporter


def run_java(
    board: str, timeout: float = DEFAULT_TIMEOUT
) -> subprocess.CompletedProcess:
    return subprocess.run(
        [
            "java",
            "-cp",
            str(CLASSES),
            "ar.edu.unrc.game2048.MainCLI",
            "--stdin",
        ],
        input=f"{board}\nq\n",
        text=True,
        capture_output=True,
        check=False,
        timeout=timeout,
    )


def _classify_process(proc: subprocess.CompletedProcess) -> Status:
    if proc.returncode == 0:
        return Status.PASS
    stderr = proc.stderr or ""
    if any(marker in stderr for marker in UNRESOLVED_STDERR_MARKERS):
        return Status.UNRESOLVED
    return Status.FAIL


if __name__ == "__main__":
    n = int(sys.argv[1]) if len(sys.argv) > 1 else 1
    timeout = float(sys.argv[2]) if len(sys.argv) > 2 else DEFAULT_TIMEOUT
    reporter = main(n, timeout=timeout)
    print()
    print(reporter.dump_report())
