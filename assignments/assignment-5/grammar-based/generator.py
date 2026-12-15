import random
import re
from collections.abc import Callable
from typing import Any

NONTERMINAL_PATTERN = re.compile(r"<[^<>]+>")

Resolved = dict[str, Any]
ExpandFn = Callable[[str], str]
GeneratorFn = Callable[[dict[str, Any], Resolved, ExpandFn], str]


def _generate_integer(rule: dict[str, Any], _resolved: Resolved, _expand: ExpandFn) -> str:
    """Generate a random integer in [min, max]."""
    return str(random.randint(rule["min"], rule["max"]))


def _generate_list(rule: dict[str, Any], resolved: Resolved, expand: ExpandFn) -> str:
    """Generate a separated list of expanded elements with static or derived count."""
    count_spec = rule["count"]
    count = count_spec(resolved) if callable(count_spec) else count_spec
    separator = rule.get("separator", ",")
    return separator.join(expand(rule["element"]) for _ in range(count))


DEFAULT_GENERATORS: dict[str, GeneratorFn] = {
    "integer": _generate_integer,
    "list": _generate_list,
}


class GrammarGenerator:
    """Expands a grammar into a string, storing resolved symbol values in a dictionary."""

    def __init__(
        self,
        grammar: dict[str, Any],
        generators: dict[str, GeneratorFn] | None = None,
    ) -> None:
        self.grammar = grammar
        self._generators: dict[str, GeneratorFn] = {
            **DEFAULT_GENERATORS,
            **(generators or {}),
        }
        self._resolved: Resolved = {}

    def register(self, name: str, fn: GeneratorFn) -> None:
        """Register a custom generator handler by name."""
        self._generators[name] = fn

    def generate(self, symbol: str) -> str:
        """Entry point: generate a complete output starting from `symbol`."""
        self._resolved = {}
        return self.expand(symbol)

    def expand(self, symbol: str) -> str:
        """Expand a single non-terminal symbol and record its resolved value."""
        rule = self.grammar[symbol]

        if isinstance(rule, list):
            production = random.choice(rule)
            text = self.expand_production(production)
            self._resolved[symbol] = text
            return text

        return self._expand_generator(symbol, rule)

    def expand_production(self, production: str) -> str:
        """Replace every <nonterminal> in a production template with its expansion."""
        return NONTERMINAL_PATTERN.sub(
            lambda match: self.expand(match.group()),
            production,
        )

    def _expand_generator(self, symbol: str, rule: dict[str, Any]) -> str:
        generator_type = rule["generator"]
        handler = self._generators.get(generator_type)
        if handler is None:
            raise ValueError(f"Unknown generator: {generator_type}")
        text = handler(rule, self._resolved, self.expand)
        self._resolved[symbol] = int(text) if generator_type == "integer" else text
        return text
