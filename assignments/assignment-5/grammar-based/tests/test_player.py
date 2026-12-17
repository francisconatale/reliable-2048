import subprocess
from unittest.mock import MagicMock

import main as main_module
import player
from reporter import ExecutionReporter, Status


def _proc(rc=0, out="", err=""):
    return subprocess.CompletedProcess(args=[], returncode=rc, stdout=out, stderr=err)


def test_move_fuzzer_comes_from_assignment_3():
    fuzzer = player.make_move_fuzzer(5, 8)
    moves = fuzzer.fuzz().split()
    assert moves[-1] == "q"
    assert set(moves[:-1]) <= {"A", "S", "W", "D"}
    assert 5 <= len(moves) - 1 < 8


def test_classify_play_ignores_jvm_banners():
    banner = "Picked up JAVA_TOOL_OPTIONS: -Dfoo=bar\n"
    assert player.classify_play(_proc(0, err=banner)) == Status.PASS
    assert player.classify_play(_proc(1, err=banner)) == Status.FAIL
    assert player.classify_play(_proc(0, err=banner + "AssertionError")) == Status.FAIL
    assert player.classify_play(_proc(1, err="NoClassDefFoundError"), ("NoClassDefFoundError",)) == Status.UNRESOLVED


def test_run_java_board_as_arg_and_moves_via_stdin(monkeypatch):
    captured = {}

    def fake_run(cmd, **kwargs):
        captured["cmd"], captured["input"] = cmd, kwargs["input"]
        return _proc()

    monkeypatch.setattr(subprocess, "run", fake_run)
    main_module.run_java("0,2,0,2", moves="A\nW\nq\n", assertions=True)
    assert captured["cmd"][-1] == "0,2,0,2"
    assert captured["input"] == "A\nW\nq\n"
    assert "-ea" in captured["cmd"]


def test_only_passing_boards_are_played(monkeypatch):
    mock_run = MagicMock(side_effect=[
        _proc(0),                      # board 1 accepted
        _proc(0),                      # ... game 1 ok
        _proc(1, err="bad board"),     # board 2 rejected -> not played
        _proc(0),                      # board 3 accepted
        _proc(1, err="Exception in thread main"),  # ... game 3 fails
    ])
    monkeypatch.setattr(main_module, "run_java", mock_run)

    reporter = main_module.main(3, verbose=False)

    assert mock_run.call_count == 5
    assert [r.play_status for r in reporter.results] == [Status.PASS, None, Status.FAIL]
    assert reporter.results[0].moves.endswith("q\n")
    assert len(reporter.played) == 2
    assert len(reporter.play_fails) == 1
    report = reporter.dump_report()
    assert "Run #3 [PLAY FAIL]" in report
    assert "Games played: 2" in report
    assert "Run #1" not in report


def test_play_timeout_is_unresolved(monkeypatch):
    mock_run = MagicMock(side_effect=[_proc(0), subprocess.TimeoutExpired("java", 10)])
    monkeypatch.setattr(main_module, "run_java", mock_run)
    reporter = main_module.main(1, verbose=False)
    assert reporter.results[0].status == Status.PASS
    assert reporter.results[0].play_status == Status.UNRESOLVED


def test_summary_without_play_is_unchanged():
    assert "Play Summary" not in ExecutionReporter().summary()
