import pytest

from generator import GrammarGenerator
from grammar import START_SYMBOL, build_grammar
from mutator import mutate
from reporter import ExecutionReporter, ExecutionResult, Status

REJECT = (
    'Exception in thread "main" java.lang.IllegalArgumentException: Board elements '
    "count must be a positive perfect square. Got 11 cells.\n"
    "\tat ar.utils.BoardParser.parse(BoardParser.java:23)\n"
)
BUG = (
    'Exception in thread "main" java.lang.NullPointerException\n'
    "\tat ar.edu.unrc.game2048.model.Game.move(Game.java:10)\n"
)


def test_build_grammar_respects_size_range():
    gen = GrammarGenerator(build_grammar(2, 4))
    for _ in range(50):
        size = int(gen.generate(START_SYMBOL).split(" ", 1)[0])
        assert 2 <= size <= 4


def test_build_grammar_rejects_bad_range():
    with pytest.raises(ValueError):
        build_grammar(5, 2)


def test_zero_mutations_keeps_board():
    board = ["2", "4", "0", "8"]
    for _ in range(30):
        assert mutate(2, board, max_mutations=0) == board


def _res(i, stderr, status=Status.FAIL):
    return ExecutionResult(i, "2", "2,0", status, returncode=1, stderr=stderr)


def test_parser_rejections_are_separated_from_unexpected_failures():
    rep = ExecutionReporter()
    rep.record(_res(1, REJECT))
    rep.record(_res(2, BUG))
    assert [r.index for r in rep.rejections] == [1]
    assert [r.index for r in rep.unexpected_fails] == [2]
    summary = rep.summary()
    assert "Fail:       2" in summary
    assert "rejected by parser (expected): 1" in summary
    assert "unexpected:                    1" in summary


def test_dump_hides_rejections_unless_requested():
    rep = ExecutionReporter()
    rep.record(_res(1, REJECT))
    rep.record(_res(2, BUG))
    hidden = rep.dump_errors()
    assert "Run #2 [FAIL]" in hidden and "Run #1" not in hidden
    assert "[REJECTED] java.lang.IllegalArgumentException" in hidden
    assert "Run #1 [FAIL]" in rep.dump_errors(show_rejections=True)


def test_numbers_are_normalized_in_error_summary():
    rep = ExecutionReporter()
    rep.record(_res(1, REJECT))
    rep.record(_res(2, REJECT.replace("11", "40")))
    assert "(x2)" in rep.dump_errors()
