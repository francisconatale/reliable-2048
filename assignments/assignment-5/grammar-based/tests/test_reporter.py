import subprocess
from unittest.mock import MagicMock

import main as main_module
from reporter import ExecutionReporter, ExecutionResult, Status


def test_reporter_empty():
    reporter = ExecutionReporter()
    assert reporter.total == 0
    assert len(reporter.passes) == 0
    assert len(reporter.fails) == 0
    assert len(reporter.unresolved) == 0
    assert "Total runs: 0" in reporter.summary()
    assert reporter.dump_errors() == "No errors recorded."


def test_reporter_records_pass_fail_and_unresolved():
    reporter = ExecutionReporter()
    reporter.record(
        ExecutionResult(
            index=1,
            size="2",
            board="0,2,2,0",
            status=Status.PASS,
            returncode=0,
            stdout="OK",
        )
    )
    reporter.record(
        ExecutionResult(
            index=2,
            size="2",
            board="invalid",
            status=Status.FAIL,
            returncode=1,
            stderr="NumberFormatException",
        )
    )
    reporter.record(
        ExecutionResult(
            index=3,
            size="2",
            board="0,2,0,2",
            status=Status.UNRESOLVED,
            returncode=1,
            stderr="Error: Could not find or load main class ar.edu.unrc.game2048.MainCLI",
        )
    )

    assert reporter.total == 3
    assert len(reporter.passes) == 1
    assert len(reporter.fails) == 1
    assert len(reporter.unresolved) == 1

    summary = reporter.summary()
    assert "Total runs: 3" in summary
    assert "Pass:       1" in summary
    assert "Fail:       1" in summary
    assert "Unresolved: 1" in summary

    errors = reporter.dump_errors()
    assert "Run #2 [FAIL]" in errors
    assert "NumberFormatException" in errors
    assert "Run #3 [UNRESOLVED]" in errors
    assert "Could not find or load main class" in errors

    report = reporter.dump_report()
    assert "=== Execution Summary ===" in report
    assert "=== Error Log Dump ===" in report


def test_main_classifies_pass_fail_and_unresolved(monkeypatch):
    mock_run = MagicMock()
    mock_run.side_effect = [
        subprocess.CompletedProcess(args=[], returncode=0, stdout="OK", stderr=""),
        subprocess.CompletedProcess(args=[], returncode=1, stdout="", stderr="Error on board"),
        subprocess.CompletedProcess(
            args=[],
            returncode=1,
            stdout="",
            stderr="Error: Could not find or load main class ar.edu.unrc.game2048.MainCLI",
        ),
    ]
    monkeypatch.setattr(main_module, "run_java", mock_run)

    reporter = main_module.main(3, verbose=False, play=False)
    assert reporter.total == 3
    assert len(reporter.passes) == 1
    assert len(reporter.fails) == 1
    assert len(reporter.unresolved) == 1
    assert reporter.fails[0].index == 2
    assert reporter.unresolved[0].index == 3


def test_main_handles_subprocess_exceptions_as_unresolved(monkeypatch):
    mock_run = MagicMock()
    mock_run.side_effect = [
        subprocess.TimeoutExpired(cmd=["java"], timeout=10.0),
        OSError("java binary not found"),
    ]
    monkeypatch.setattr(main_module, "run_java", mock_run)

    reporter = main_module.main(2, verbose=False, play=False)
    assert reporter.total == 2
    assert len(reporter.passes) == 0
    assert len(reporter.fails) == 0
    assert len(reporter.unresolved) == 2
    assert "timed out" in reporter.unresolved[0].error_message.lower()
    assert "java binary not found" in reporter.unresolved[1].error_message


def test_run_java_passes_board_as_argument(monkeypatch):
    captured_args = {}

    def mock_subprocess_run(cmd, **kwargs):
        captured_args["cmd"] = cmd
        captured_args["kwargs"] = kwargs
        return subprocess.CompletedProcess(args=cmd, returncode=0, stdout="OK", stderr="")

    monkeypatch.setattr(subprocess, "run", mock_subprocess_run)

    res = main_module.run_java("0,2,0,2")
    assert res.returncode == 0
    assert captured_args["cmd"][-1] == "0,2,0,2"
    assert captured_args["kwargs"]["input"] == "q\n"
    assert captured_args["kwargs"]["text"] is True
    assert captured_args["kwargs"]["timeout"] == 10.0


def test_classes_path_points_to_repo_target():
    assert main_module.CLASSES.parts[-2:] == ("target", "classes")
    assert main_module.CLASSES.exists()
