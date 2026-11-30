package com.github.ekrall1.aoc2026.days;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public final class Day01 implements Day {
    @Override
    public String part1(String input) {
        List<Integer> firstList = new ArrayList<>();
        List<Integer> secondList = new ArrayList<>();

        input.lines().forEach(line -> {
            String[] parts = line.trim().split("\\s+");
            if (parts.length >= 2) {
                firstList.add(Integer.parseInt(parts[0]));
                secondList.add(Integer.parseInt(parts[1]));
            }
        });

        firstList.sort(Comparator.naturalOrder());
        secondList.sort(Comparator.naturalOrder());
        int out = IntStream.range(0, firstList.size())
            .map(i -> Math.abs(firstList.get(i) - secondList.get(i)))
            .sum();
        return Integer.toString(out);
    }

    @Override
    public String part2(String input) {
        throw new UnsupportedOperationException("Day 1, part 2 is not implemented yet");
    }
}

