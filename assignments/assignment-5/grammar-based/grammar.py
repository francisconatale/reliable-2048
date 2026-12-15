CELL_VALUES = [0] + [2 ** i for i in range(1, 12)]

GRAMMAR = {
    "<input>": ["<size> <board>"],

    "<size>": {
        "generator": "integer",
        "min": 1,
        "max": 50,
    },

    "<cell>": [str(value) for value in CELL_VALUES],

    "<board>": {
        "generator": "list",
        "element": "<cell>",
        "count": lambda resolved: resolved["<size>"] ** 2,
    },
}

START_SYMBOL = "<input>"