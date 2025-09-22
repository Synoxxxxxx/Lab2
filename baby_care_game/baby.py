"""Модель состояния ребёнка для текстовой игры."""
from __future__ import annotations

from dataclasses import dataclass, field
from enum import Enum, auto
from typing import Dict


class Stat(Enum):
    """Перечень отслеживаемых характеристик малыша."""

    HUNGER = auto()
    ENERGY = auto()
    HYGIENE = auto()
    MOOD = auto()


MIN_VALUE = 0
MAX_VALUE = 100


@dataclass
class Baby:
    """Сущность ребёнка с базовыми показателями состояния."""

    name: str
    stats: Dict[Stat, int] = field(default_factory=dict)

    def __post_init__(self) -> None:
        default_stats = {
            Stat.HUNGER: 75,
            Stat.ENERGY: 70,
            Stat.HYGIENE: 70,
            Stat.MOOD: 80,
        }
        for stat, value in default_stats.items():
            self.stats.setdefault(stat, value)

    def get_stat(self, stat: Stat) -> int:
        """Возвращает текущее значение характеристики."""

        return self.stats.get(stat, MIN_VALUE)

    def feed(self) -> None:
        self._adjust(Stat.HUNGER, 18)
        self._adjust(Stat.MOOD, 6)
        self._adjust(Stat.HYGIENE, -5)

    def play(self) -> None:
        self._adjust(Stat.MOOD, 15)
        self._adjust(Stat.ENERGY, -12)
        self._adjust(Stat.HUNGER, -8)

    def sing(self) -> None:
        self._adjust(Stat.MOOD, 9)
        self._adjust(Stat.ENERGY, -4)

    def rest(self) -> None:
        self._adjust(Stat.ENERGY, 18)
        self._adjust(Stat.MOOD, 4)

    def bathe(self) -> None:
        self._adjust(Stat.HYGIENE, 20)
        self._adjust(Stat.MOOD, 5)
        self._adjust(Stat.ENERGY, -8)

    def pass_time(self) -> None:
        self._adjust(Stat.HUNGER, -12)
        self._adjust(Stat.ENERGY, -10)
        self._adjust(Stat.HYGIENE, -9)
        self._adjust(Stat.MOOD, -7)

    def change_stat(self, stat: Stat, delta: int) -> None:
        self._adjust(stat, delta)

    def is_crying(self) -> bool:
        return any(value <= 15 for value in self.stats.values())

    def is_exhausted(self) -> bool:
        return any(value <= MIN_VALUE for value in self.stats.values())

    def _adjust(self, stat: Stat, delta: int) -> None:
        current = self.stats.get(stat, MIN_VALUE)
        next_value = max(MIN_VALUE, min(MAX_VALUE, current + delta))
        self.stats[stat] = next_value


__all__ = ["Baby", "Stat", "MIN_VALUE", "MAX_VALUE"]
