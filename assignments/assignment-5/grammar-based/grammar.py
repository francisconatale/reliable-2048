CELL_VALUES = [0] + [2 ** i for i in range(1, 12)]

DEFAULT_MIN_SIZE = 1
DEFAULT_MAX_SIZE = 50


def build_grammar(min_size: int = DEFAULT_MIN_SIZE, max_size: int = DEFAULT_MAX_SIZE):
    """Grammar of "<size> <board>" with the board side in [min_size, max_size]."""
    if not 1 <= min_size <= max_size:
        raise ValueError("size range must satisfy 1 <= min_size <= max_size")
    return {
        "<input>": ["<size> <board>"],
        "<size>": {"generator": "integer", "min": min_size, "max": max_size},
        "<cell>": [str(value) for value in CELL_VALUES],
        "<board>": {
            "generator": "list",
            "element": "<cell>",
            "count": lambda resolved: resolved["<size>"] ** 2,
        },
    }


GRAMMAR = build_grammar()

START_SYMBOL = "<input>"