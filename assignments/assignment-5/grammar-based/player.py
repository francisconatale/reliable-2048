"""Play phase: once a generated board is accepted (PASS), let the Assignment 3
fuzzer play it with random moves and report whether the game failed."""

import importlib.util
import subprocess
from pathlib import Path
from types import ModuleType

from reporter import Status

FUZZER_PATH = (
    Path(__file__).resolve().parents[2] / "assignment-3" / "scripts" / "fuzzer.py"
)
JVM_NOISE_PREFIXES = ("Picked up ",)  # JAVA_TOOL_OPTIONS / _JAVA_OPTIONS banners


def load_fuzzer_module() -> ModuleType:
    """Import assignment-3/scripts/fuzzer.py without touching sys.path."""
    spec = importlib.util.spec_from_file_location("assignment3_fuzzer", FUZZER_PATH)
    if spec is None or spec.loader is None:
        raise ImportError(f"Cannot load fuzzer from {FUZZER_PATH}")
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


def make_move_fuzzer(min_moves: int = 10, max_moves: int = 50):
    """RandomFuzzer from assignment 3: A/S/W/D moves followed by 'q'."""
    return load_fuzzer_module().RandomFuzzer(
        min_length=min_moves, max_length=max_moves
    )


def meaningful_stderr(stderr: str | None) -> str:
    """stderr without the JVM's own startup banners."""
    lines = [
        line
        for line in (stderr or "").splitlines()
        if line.strip() and not line.startswith(JVM_NOISE_PREFIXES)
    ]
    return "\n".join(lines)


def classify_play(proc: subprocess.CompletedProcess, unresolved_markers=()) -> Status:
    """Same criterion as the assignment-3 CLIRunner: non-zero exit or anything
    on stderr (uncaught exception, AssertionError with -ea) means FAIL."""
    stderr = meaningful_stderr(proc.stderr)
    if any(marker in stderr for marker in unresolved_markers):
        return Status.UNRESOLVED
    if proc.returncode != 0 or stderr:
        return Status.FAIL
    return Status.PASS
