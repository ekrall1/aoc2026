package com.github.ekrall1.aoc2026.days;

public final class Days {
    private Days() {}

    public static Day forDay(int day) {
        return switch (day) {
            case 1 -> new Day01();
            case 2 -> new Day02();
            case 3 -> new Day03();
            case 4 -> new Day04();
            case 5 -> new Day05();
            case 6 -> new Day06();
            case 7 -> new Day07();
            case 8 -> new Day08();
            case 9 -> new Day09();
            case 10 -> new Day10();
            case 11 -> new Day11();
            default -> throw new IllegalArgumentException("Day " + day + " is not implemented yet");
        };
    }
}

