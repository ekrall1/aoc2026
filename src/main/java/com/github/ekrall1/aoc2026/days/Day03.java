package com.github.ekrall1.aoc2026.days;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public final class Day03 implements Day {

    public record Pair<T, U>(T first, U second) {
    };

    private Set<Pair<Integer, Integer>> set = new HashSet<>();

    private void populateSet(List<String> inputLines, int rows, int cols) {
        IntStream.range(0, rows).forEach(
                idx -> {
                    var line = inputLines.get(idx);
                    IntStream.range(0, cols).forEach(
                            pos -> {
                                if (line.charAt(pos) == '#') {
                                    set.add(new Pair<>(idx, pos));
                                }
                            });
                });
    }

    private int findSquares(int r, int c, int rows, int cols) {
        int squares = 0;
        int d = 1;
        while (r + d < rows && c + d < cols) {
            if (set.contains(new Pair<>(r + d, c)) && set.contains(new Pair<>(r, c + d))
                    && set.contains(new Pair<>(r + d, c + d))) {
                squares += 1;
            }
            d += 1;
        }
        return squares;
    }

    private int traverseAndCount(List<String> inputLines, int rows, int cols) {
        int totalSquares = 0;
        for (var idx = 0; idx < rows; idx++) {
            var line = inputLines.get(idx);
            for (var pos = 0; pos < cols; pos++) {
                if (line.charAt(pos) == '#') {
                    totalSquares += findSquares(idx, pos, rows, cols);
                }
            }
        }
        return totalSquares;
    }

    @Override
    public String part1(String input) {

        List<String> lines = input.lines().toList();
        int rows = lines.size();
        int cols = lines.get(0).length();
        populateSet(lines, rows, cols);

        return Integer.toString(traverseAndCount(lines, rows, cols));
    };

    @Override
    public String part2(String input) {
        return "";
    };

}
