import random
import re
from collections.abc import Callable
from typing import Any

NONTERMINAL_PATTERN = re.compile(r"<[^<>]+>")

ResolvedSymbols = dict[str, Any]
SymbolExpander = Callable[[str], str]
GeneratorHandler = Callable[[dict[str, Any], ResolvedSymbols, SymbolExpander], str]


def _generate_integer(
    rule: dict[str, Any],
    _resolved_symbols: ResolvedSymbols,
    _expand_symbol: SymbolExpander,
) -> str:
    """Generate a random integer in [min, max]."""
    return str(random.randint(rule["min"], rule["max"]))


def _generate_list(
    rule: dict[str, Any],
    resolved_symbols: ResolvedSymbols,
    expand_symbol: SymbolExpander,
) -> str:
    """Generate a separated list of expanded elements with static or derived count."""
    count_spec = rule["count"]
    count = count_spec(resolved_symbols) if callable(count_spec) else count_spec
    separator = rule.get("separator", ",")
    return separator.join(expand_symbol(rule["element"]) for _ in range(count))


DEFAULT_GENERATORS: dict[str, GeneratorHandler] = {
    "integer": _generate_integer,
    "list": _generate_list,
}


class GrammarGenerator:
    def __init__(
        self,
        grammar: dict[str, Any],
        generators: dict[str, GeneratorHandler] | None = None,
    ) -> None:
        self.grammar = grammar
        self._generators: dict[str, GeneratorHandler] = {
            **DEFAULT_GENERATORS,
            **(generators or {}),
        }
        self._resolved_symbols: ResolvedSymbols = {}

    def register(self, name: str, handler: GeneratorHandler) -> None:
        self._generators[name] = handler

    def generate(self, symbol: str) -> str:
        self._resolved_symbols = {}
        return self.expand(symbol)

    def expand(self, symbol: str) -> str:
        rule = self.grammar[symbol]
        
        # if rule is a list, pick a random production and expand
        if isinstance(rule, list):
            production = random.choice(rule)
            expanded_text = self.expand_production(production)
            self._resolved_symbols[symbol] = expanded_text
            return expanded_text

        if isinstance(rule, dict):
            return self._expand_generator(symbol, rule)

        raise TypeError(f"Unsupported rule type for {symbol}: {type(rule).__name__}")

    def _expand_match(self, match: re.Match[str]) -> str:
        return self.expand(match.group())

    def expand_production(self, production: str) -> str:
        return NONTERMINAL_PATTERN.sub(self._expand_match, production)

    def _expand_generator(self, symbol: str, rule: dict[str, Any]) -> str:
        generator_type = rule["generator"]
        handler = self._generators.get(generator_type)
        if handler is None:
            raise ValueError(f"Unknown generator: {generator_type}")
        generated_text = handler(rule, self._resolved_symbols, self.expand)
        self._resolved_symbols[symbol] = (
            int(generated_text) if generator_type == "integer" else generated_text
        )
        return generated_text
