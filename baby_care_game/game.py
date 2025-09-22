"""Текстовая игра по уходу за ребёнком."""
from __future__ import annotations

import random
import sys
from typing import Optional, TextIO

from .baby import Baby, Stat


class BabyCareGame:
    """Игровой цикл управления состоянием малыша."""

    TARGET_TURNS = 12

    def __init__(
        self,
        *,
        baby: Optional[Baby] = None,
        rng: Optional[random.Random] = None,
        input_stream: Optional[TextIO] = None,
        output_stream: Optional[TextIO] = None,
    ) -> None:
        self.baby = baby or Baby("Солнышко")
        self.rng = rng or random.Random()
        self.input_stream = input_stream
        self.output_stream = output_stream or sys.stdout

        self.turn_count = 0
        self.running = True

    def start(self) -> None:
        """Запускает основной игровой цикл."""

        self._print_intro()

        while self.running and self.turn_count < self.TARGET_TURNS:
            self._show_status()
            action_completed = self._handle_player_action()
            if not self.running:
                break
            if action_completed:
                self._proceed_time()

        if self.running and not self.baby.is_exhausted():
            self._say("")
            self._say("Поздравляем! Вы достойно справились с уходом за ребёнком на протяжении всего дня.")
            self._say("Сегодняшние заботы закончены — отдыхайте!")

    def _print_intro(self) -> None:
        self._say("Добро пожаловать в текстовую игру 'День няни'!")
        self._say(f"Ваша задача — ухаживать за малышом по имени {self.baby.name}.")
        self._say("У ребёнка есть четыре состояния: сытость, энергия, чистота и настроение.")
        self._say("Каждый ход символизирует час. Продержитесь 12 часов, не доводя показатели до нуля.")
        self._say("")
        self._say("Доступные команды:")
        self._say("  кормить — накормить ребёнка")
        self._say("  играть — поиграть и поднять настроение")
        self._say("  купать — искупать малыша")
        self._say("  отдых — уложить спать")
        self._say("  песня — спеть колыбельную")
        self._say("  помощь — вывести список команд")
        self._say("  выход — завершить игру досрочно")
        self._say("")

    def _show_status(self) -> None:
        self._say("--- Состояние малыша ---")
        self._say(f"Сытость:   {self.baby.get_stat(Stat.HUNGER):3d}")
        self._say(f"Энергия:   {self.baby.get_stat(Stat.ENERGY):3d}")
        self._say(f"Чистота:   {self.baby.get_stat(Stat.HYGIENE):3d}")
        self._say(f"Настроение:{self.baby.get_stat(Stat.MOOD):3d}")
        self._say("")

    def _handle_player_action(self) -> bool:
        answer = self._prompt("Что вы будете делать? ")
        if answer is None:
            self.running = False
            self._say("")
            self._say("Ввод закончился. Игра завершается досрочно.")
            return False

        choice = answer.strip().lower()
        if choice == "кормить":
            self._feed()
            return True
        if choice == "играть":
            self._play()
            return True
        if choice == "купать":
            self._bathe()
            return True
        if choice == "отдых":
            self._rest()
            return True
        if choice == "песня":
            self._sing()
            return True
        if choice == "помощь":
            self._print_help()
            return False
        if choice == "выход":
            self.running = False
            self._say("Вы решили завершить смену. Малыш отправился к другой няне.")
            return False

        self._say("Неизвестная команда. Попробуйте ещё раз.")
        return False

    def _feed(self) -> None:
        self.baby.feed()
        self._say("Вы приготовили тёплую кашу и покормили малыша.")
        self._advance_turn()

    def _play(self) -> None:
        self.baby.play()
        self._say("Вы устроили игру в прятки. Смех малыша наполняет комнату!")
        self._advance_turn()

    def _bathe(self) -> None:
        self.baby.bathe()
        self._say("Пенное купание прошло на ура — малыш сияет чистотой.")
        self._advance_turn()

    def _rest(self) -> None:
        self.baby.rest()
        self._say("Вы укачали малыша, и он мирно задремал.")
        self._advance_turn()

    def _sing(self) -> None:
        self.baby.sing()
        self._say("Тихая колыбельная помогла успокоить ребёнка.")
        self._advance_turn()

    def _print_help(self) -> None:
        self._say("")
        self._say("Напоминание о командах: кормить, играть, купать, отдых, песня, помощь, выход.")
        self._say("")

    def _advance_turn(self) -> None:
        self.turn_count += 1
        if self.baby.is_crying():
            self._say("Малыш выглядит растерянным — возможно, стоит уделить внимание другим нуждам.")
        self._trigger_random_event()

    def _proceed_time(self) -> None:
        self.baby.pass_time()
        if self.baby.is_exhausted():
            self.running = False
            self._say("")
            self._say("К сожалению, вы не справились с заботой. Одна из потребностей малыша исчерпана.")
            self._say("Попробуйте снова — опыт приходит с практикой!")

    def _trigger_random_event(self) -> None:
        if self.rng.randint(0, 99) >= 35:
            return

        outcome = self.rng.randint(0, 3)
        if outcome == 0:
            self._say("Случайное событие: неожиданно пришла бабушка и принесла любимое пюре!")
            self._say("Сытость и настроение заметно выросли.")
            self.baby.change_stat(Stat.HUNGER, 12)
            self.baby.change_stat(Stat.MOOD, 10)
        elif outcome == 1:
            self._say("Случайное событие: малыш испугался громкого шума с улицы.")
            self._say("Настроение немного упало, придётся его успокоить.")
            self.baby.change_stat(Stat.MOOD, -12)
        elif outcome == 2:
            self._say("Случайное событие: малыш устроил беспорядок во время игры!")
            self._say("Чистота снизилась, но настроение поднялось.")
            self.baby.change_stat(Stat.HYGIENE, -15)
            self.baby.change_stat(Stat.MOOD, 6)
        else:
            self._say("Случайное событие: короткий дневной сон пришёлся очень кстати.")
            self._say("Энергия восполнилась, но малыш может проголодаться после сна.")
            self.baby.change_stat(Stat.ENERGY, 14)
            self.baby.change_stat(Stat.HUNGER, -8)

    def _prompt(self, message: str) -> Optional[str]:
        self.output_stream.write(message)
        self.output_stream.flush()

        if self.input_stream is not None:
            line = self.input_stream.readline()
            if line == "":
                return None
            return line.rstrip("\n")

        try:
            return input()
        except EOFError:
            return None

    def _say(self, text: str) -> None:
        print(text, file=self.output_stream)
        self.output_stream.flush()


__all__ = ["BabyCareGame"]
