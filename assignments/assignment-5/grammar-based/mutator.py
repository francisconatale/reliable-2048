import random

from grammar import CELL_VALUES

MAX = 100


def mutate(
    size: int | str, board: list[str], max_mutations: int = 3
) -> list[str]:
    """Apply 0 to `max_mutations` random mutations to a copy of the board."""
    mutated_board = list(board)
    for _ in range(random.randint(0, max_mutations)):
        mutation = random.choice(mutations)
        mutated_board = mutation(int(size), mutated_board)
    return mutated_board


def delete(size: int, board: list[str]) -> list[str]:
    if not board:
        return board
    count = _sample_count(size, board)
    if count > 0:
        for idx in sorted(random.sample(range(len(board)), count), reverse=True):
            board.pop(idx)
    return board


def modify(size: int, board: list[str]) -> list[str]:
    if not board:
        return board
    count = _sample_count(size, board)
    if count > 0:
        for idx in random.sample(range(len(board)), count):
            board[idx] = str(int(board[idx]) + random.randint(0, MAX))
    return board


def add(size: int, board: list[str]) -> list[str]:
    for _ in range(random.randint(0, MAX)):
        idx = random.randint(0, len(board))
        board.insert(idx, str(random.choice(CELL_VALUES)))
    return board


def none(size: int, board: list[str]) -> list[str]:
    return board


def _sample_count(size: int, board: list[str]) -> int:
    upper = min(size, MAX) if size > 0 else MAX
    return min(len(board), random.randint(0, upper))


mutations = [none, delete, modify, add]
