import random

from grammar import CELL_VALUES

MAX = 100


class Mutator:
    """Applies 0 to 3 random mutations to a generated board."""

    def mutate(self, size: int | str, board: list[int]) -> list[int]:
        mutated_board = list(board)
        for _ in range(random.randint(0, 3)):
            mutation = random.choice(mutations)
            mutated_board = mutation(int(size), mutated_board)
        return mutated_board


def delete(size: int, board: list[int]) -> list[int]:
    if not board:
        return board
    count = _sample_count(size, board)
    if count > 0:
        for idx in sorted(random.sample(range(len(board)), count), reverse=True):
            board.pop(idx)
    return board


def modify(size: int, board: list[int]) -> list[int]:
    if not board:
        return board
    count = _sample_count(size, board)
    if count > 0:
        for idx in random.sample(range(len(board)), count):
            board[idx] += random.randint(0, MAX)
    return board


def add(size: int, board: list[int]) -> list[int]:
    for _ in range(random.randint(0, MAX)):
        idx = random.randint(0, len(board))
        board.insert(idx, random.choice(CELL_VALUES))
    return board


def none(size: int, board: list[int]) -> list[int]:
    return board


def _sample_count(size: int, board: list[int]) -> int:
    upper = min(size, MAX) if size > 0 else MAX
    return min(len(board), random.randint(0, upper))


mutations = [none, delete, modify, add]
