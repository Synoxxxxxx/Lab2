package org.example.game;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 * Текстовая игра, в которой игрок ухаживает за ребёнком.
 * Цель — продержаться 12 игровых часов, поддерживая показатели ребёнка
 * на приемлемом уровне. Игра предоставляет несколько действий для ухода,
 * а также случайные события, которые добавляют разнообразия.
 */
public class BabyCareGame {
    private static final int TARGET_TURNS = 12;

    private final Scanner scanner;
    private final Random random;
    private final Baby baby;

    private int turnCount = 0;
    private boolean running = true;

    public BabyCareGame() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.baby = new Baby("Солнышко");
    }

    public void start() {
        printIntro();

        while (running && turnCount < TARGET_TURNS) {
            showStatus();
            boolean actionCompleted = handlePlayerAction();
            if (!running) {
                break;
            }
            if (actionCompleted) {
                proceedTime();
            }
        }

        if (running && !baby.isExhausted()) {
            System.out.println();
            System.out.println("Поздравляем! Вы достойно справились с уходом за ребёнком на протяжении всего дня.");
            System.out.println("Сегодняшние заботы закончены — отдыхайте!");
        }
    }

    private void printIntro() {
        System.out.println("Добро пожаловать в текстовую игру 'День няни'!");
        System.out.println("Ваша задача — ухаживать за малышом по имени " + baby.getName() + ".");
        System.out.println("У ребёнка есть четыре состояния: сытость, энергия, чистота и настроение.");
        System.out.println("Каждый ход символизирует час. Продержитесь 12 часов, не доводя показатели до нуля.");
        System.out.println();
        System.out.println("Доступные команды:");
        System.out.println("  кормить — накормить ребёнка");
        System.out.println("  играть — поиграть и поднять настроение");
        System.out.println("  купать — искупать малыша");
        System.out.println("  отдых — уложить спать");
        System.out.println("  песня — спеть колыбельную");
        System.out.println("  помощь — вывести список команд");
        System.out.println("  выход — завершить игру досрочно");
        System.out.println();
    }

    private void showStatus() {
        System.out.println("--- Состояние малыша ---");
        System.out.printf(Locale.US, "Сытость:   %3d\n", baby.getStat(Baby.Stat.HUNGER));
        System.out.printf(Locale.US, "Энергия:   %3d\n", baby.getStat(Baby.Stat.ENERGY));
        System.out.printf(Locale.US, "Чистота:   %3d\n", baby.getStat(Baby.Stat.HYGIENE));
        System.out.printf(Locale.US, "Настроение:%3d\n", baby.getStat(Baby.Stat.MOOD));
        System.out.println();
    }

    private boolean handlePlayerAction() {
        System.out.print("Что вы будете делать? ");
        String input = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        switch (input) {
            case "кормить":
                feed();
                return true;
            case "играть":
                play();
                return true;
            case "купать":
                bathe();
                return true;
            case "отдых":
                rest();
                return true;
            case "песня":
                sing();
                return true;
            case "помощь":
                printHelp();
                return false;
            case "выход":
                running = false;
                System.out.println("Вы решили завершить смену. Малыш отправился к другой няне.");
                return false;
            default:
                System.out.println("Неизвестная команда. Попробуйте ещё раз.");
                return false;
        }
    }

    private void feed() {
        baby.feed();
        System.out.println("Вы приготовили тёплую кашу и покормили малыша.");
        advanceTurn();
    }

    private void play() {
        baby.play();
        System.out.println("Вы устроили игру в прятки. Смех малыша наполняет комнату!");
        advanceTurn();
    }

    private void bathe() {
        baby.bathe();
        System.out.println("Пенное купание прошло на ура — малыш сияет чистотой.");
        advanceTurn();
    }

    private void rest() {
        baby.rest();
        System.out.println("Вы укачали малыша, и он мирно задремал.");
        advanceTurn();
    }

    private void sing() {
        baby.sing();
        System.out.println("Тихая колыбельная помогла успокоить ребёнка.");
        advanceTurn();
    }

    private void printHelp() {
        System.out.println();
        System.out.println("Напоминание о командах: кормить, играть, купать, отдых, песня, помощь, выход.");
        System.out.println();
    }

    private void advanceTurn() {
        turnCount++;
        if (baby.isCrying()) {
            System.out.println("Малыш выглядит растерянным — возможно, стоит уделить внимание другим нуждам.");
        }
        triggerRandomEvent();
    }

    private void proceedTime() {
        baby.passTime();
        if (baby.isExhausted()) {
            running = false;
            System.out.println();
            System.out.println("К сожалению, вы не справились с заботой. Одна из потребностей малыша исчерпана.");
            System.out.println("Попробуйте снова — опыт приходит с практикой!");
        }
    }

    private void triggerRandomEvent() {
        if (random.nextInt(100) >= 35) {
            return;
        }

        int outcome = random.nextInt(4);
        switch (outcome) {
            case 0:
                System.out.println("Случайное событие: неожиданно пришла бабушка и принесла любимое пюре!");
                System.out.println("Сытость и настроение заметно выросли.");
                baby.changeStat(Baby.Stat.HUNGER, 12);
                baby.changeStat(Baby.Stat.MOOD, 10);
                break;
            case 1:
                System.out.println("Случайное событие: малыш испугался громкого шума с улицы.");
                System.out.println("Настроение немного упало, придётся его успокоить.");
                baby.changeStat(Baby.Stat.MOOD, -12);
                break;
            case 2:
                System.out.println("Случайное событие: малыш устроил беспорядок во время игры!");
                System.out.println("Чистота снизилась, но настроение поднялось.");
                baby.changeStat(Baby.Stat.HYGIENE, -15);
                baby.changeStat(Baby.Stat.MOOD, 6);
                break;
            default:
                System.out.println("Случайное событие: короткий дневной сон пришёлся очень кстати.");
                System.out.println("Энергия восполнилась, но малыш может проголодаться после сна.");
                baby.changeStat(Baby.Stat.ENERGY, 14);
                baby.changeStat(Baby.Stat.HUNGER, -8);
                break;
        }
    }
}
