package com.github.ekrall1.aoc2026.days;

import java.util.*;
import java.util.stream.*;

public final class Day01 implements Day {
    @Override
    public String part1(String input) {

        HashMap<Integer, Integer> map = new HashMap<>();

        input.lines().forEach(line -> {
            String[] parts = line.trim().split("\\s+");
            if (parts.length == 1) {
                var cur = Integer.parseInt(parts[0]);
                map.put(cur, map.getOrDefault(cur, 0) + 1);
            }
        });

        List<Integer> sortedKeys = map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        return Integer.toString(sortedKeys.subList(0, 3).stream().reduce(1, (x, y) -> x * y));
    }

    @Override
    public String part2(String input) {

        HashMap<Integer, Integer> map = new HashMap<>();

        input.lines().forEach(line -> {
            String[] parts = line.trim().split("\\s+");
            if (parts.length == 1) {
                var cur = Integer.parseInt(parts[0]);
                map.put(cur, map.getOrDefault(cur, 0) + 1);
            }
        });

        List<Integer> sortedKeys = map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        return Integer.toString(sortedKeys.subList(0, 3).stream().reduce(1, (x, y) -> x * y));
    }
}
