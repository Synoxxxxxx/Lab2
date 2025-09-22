package org.example.game;

import java.util.EnumMap;
import java.util.Map;

/**
 * Сущность, описывающая состояние ребёнка.
 * В игре используются четыре основные характеристики: сытость, энергия,
 * чистота и настроение. Каждая характеристика находится в диапазоне от 0 до 100.
 */
public class Baby {
    public enum Stat {
        HUNGER,
        ENERGY,
        HYGIENE,
        MOOD
    }

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 100;

    private final String name;
    private final Map<Stat, Integer> stats = new EnumMap<>(Stat.class);

    public Baby(String name) {
        this.name = name;
        stats.put(Stat.HUNGER, 75);
        stats.put(Stat.ENERGY, 70);
        stats.put(Stat.HYGIENE, 70);
        stats.put(Stat.MOOD, 80);
    }

    public String getName() {
        return name;
    }

    public int getStat(Stat stat) {
        return stats.getOrDefault(stat, 0);
    }

    public void feed() {
        adjust(Stat.HUNGER, 18);
        adjust(Stat.MOOD, 6);
        adjust(Stat.HYGIENE, -5);
    }

    public void play() {
        adjust(Stat.MOOD, 15);
        adjust(Stat.ENERGY, -12);
        adjust(Stat.HUNGER, -8);
    }

    public void sing() {
        adjust(Stat.MOOD, 9);
        adjust(Stat.ENERGY, -4);
    }

    public void rest() {
        adjust(Stat.ENERGY, 18);
        adjust(Stat.MOOD, 4);
    }

    public void bathe() {
        adjust(Stat.HYGIENE, 20);
        adjust(Stat.MOOD, 5);
        adjust(Stat.ENERGY, -8);
    }

    public void passTime() {
        adjust(Stat.HUNGER, -12);
        adjust(Stat.ENERGY, -10);
        adjust(Stat.HYGIENE, -9);
        adjust(Stat.MOOD, -7);
    }

    public void changeStat(Stat stat, int delta) {
        adjust(stat, delta);
    }

    public boolean isCrying() {
        return stats.values().stream().anyMatch(value -> value <= 15);
    }

    public boolean isExhausted() {
        return stats.values().stream().anyMatch(value -> value <= MIN_VALUE);
    }

    private void adjust(Stat stat, int delta) {
        int current = stats.getOrDefault(stat, 0);
        int next = Math.max(MIN_VALUE, Math.min(MAX_VALUE, current + delta));
        stats.put(stat, next);
    }
}
