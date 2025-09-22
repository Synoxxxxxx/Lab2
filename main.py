"""Точка входа для запуска текстовой игры об уходе за ребёнком."""
from baby_care_game import BabyCareGame


def main() -> None:
    game = BabyCareGame()
    game.start()


if __name__ == "__main__":
    main()
