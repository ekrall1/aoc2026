package com.github.ekrall1.aoc2026.days;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class Day01 implements Day {

    private HashMap<Integer, Integer> createMap(String input) {

        HashMap<Integer, Integer> map = new HashMap<>();

        input.lines().forEach(line -> {
            String val = line.trim();
            var cur = Integer.parseInt(val);
            map.put(cur, map.getOrDefault(cur, 0) + 1);
        });

        return map;
    }

    private List<Integer> sortKeys(HashMap<Integer, Integer> map) {
        return map.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue()).map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    @Override
    public String part1(String input) {

        var map = createMap(input);

        var sortedKeys = sortKeys(map).reversed();

        return Integer.toString(sortedKeys.subList(0, 3).stream().reduce(1, (x, y) -> x * y));
    }

    @Override
    public String part2(String input) {

        var map = createMap(input);

        var sortedKeys = sortKeys(map);

        return Integer.toString(sortedKeys.subList(0, 3).stream().reduce(1, (x, y) -> x * y));
    }
}
