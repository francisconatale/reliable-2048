import subprocess
import sys
from pathlib import Path

from generator import GrammarGenerator
from grammar import GRAMMAR, START_SYMBOL
from mutator import mutate
from reporter import ExecutionReporter, ExecutionResult, Status

CLASSES = Path(__file__).resolve().parents[3] / "target" / "classes"
DEFAULT_TIMEOUT: float = 10.0
UNRESOLVED_STDERR_MARKERS = (
    "Could not find or load main class",
    "NoClassDefFoundError",
    "UnsupportedClassVersionError",
)


def _generate_fuzz_input(generator: GrammarGenerator) -> tuple[str, str]:
    """Generate a valid board from the grammar and apply random mutations."""
    generated = generator.generate(START_SYMBOL)
    size_str, raw_board = generated.split(" ", 1)
    mutated_cells = mutate(size_str, raw_board.split(","))
    return size_str, ",".join(mutated_cells)


def _execute_case(
    index: int, size_str: str, board: str, timeout: float
) -> ExecutionResult:
    """Run the Java CLI with a board input and classify the outcome."""
    try:
        proc = run_java(board, timeout=timeout)
        return ExecutionResult(
            index=index,
            size=size_str,
            board=board,
            status=_classify_process(proc),
            returncode=proc.returncode,
            stdout=proc.stdout,
            stderr=proc.stderr,
        )
    except (subprocess.TimeoutExpired, subprocess.SubprocessError, OSError) as exc:
        return ExecutionResult(
            index=index,
            size=size_str,
            board=board,
            status=Status.UNRESOLVED,
            error_message=str(exc),
        )


def main(
    n: int, verbose: bool = True, timeout: float = DEFAULT_TIMEOUT
) -> ExecutionReporter:
    """Run `n` fuzzing iterations against the Java CLI and return the report."""
    generator = GrammarGenerator(GRAMMAR)
    reporter = ExecutionReporter()

    for i in range(1, n + 1):
        size_str, board = _generate_fuzz_input(generator)
        result = _execute_case(i, size_str, board, timeout)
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
