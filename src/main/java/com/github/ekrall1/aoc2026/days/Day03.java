package com.github.ekrall1.aoc2026.days;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public final class Day03 implements Day {

    private record Pair<T>(T first, T second) {
    };

    private record PairTuple<T>(Pair<T> p1, Pair<T> p2) {
    };

    private Set<Pair<Integer>> populateSet(List<String> inputLines, int rows, int cols) {
        Set<Pair<Integer>> set = new HashSet<>();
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
        return set;
    }

    private int findSquares(Set<Pair<Integer>> set, int r, int c, int rows, int cols) {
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

    private int traverseAndCount(Set<Pair<Integer>> set, List<String> inputLines, int rows, int cols) {
        int totalSquares = 0;
        for (var idx = 0; idx < rows; idx++) {
            var line = inputLines.get(idx);
            for (var pos = 0; pos < cols; pos++) {
                if (line.charAt(pos) == '#') {
                    totalSquares += findSquares(set, idx, pos, rows, cols);
                }
            }
        }
        return totalSquares;
    }

    private List<Pair<Integer>> makePairList(Set<Pair<Integer>> set) {
        List<Pair<Integer>> pairList = new ArrayList<>(set);
        return pairList;
    }

    private PairTuple<Integer> rotatePair(Pair<Integer> p1, Pair<Integer> p2) {
        var dr = p2.first - p1.first;
        var dc = p2.second - p1.second;
        Pair<Integer> p3 = new Pair<>(p1.first - dc, p1.second + dr);
        Pair<Integer> p4 = new Pair<>(p2.second - dc, p2.second + dr);
        return new PairTuple<>(p3, p4);
    }

    private int traverseRotateAndCount(List<Pair<Integer>> pairList, Set<Pair<Integer>> set) {
        int totalSquares = 0;
        for (var i = 0; i < pairList.size(); i++) {
            Pair<Integer> p1 = pairList.get(i);

            for (var j = 0; j < pairList.size(); j++) {
                if (i == j)
                    continue;

                Pair<Integer> p2 = pairList.get(j);
                PairTuple<Integer> corners = rotatePair(p1, p2);

                if (set.contains(corners.p1) && set.contains(corners.p2)) {
                    totalSquares++;
                }
            }
        }
        return totalSquares / 4;
    }

    @Override
    public String part1(String input) {

        List<String> lines = input.lines().toList();
        int rows = lines.size();
        int cols = lines.get(0).length();
        var set = populateSet(lines, rows, cols);

        return Integer.toString(traverseAndCount(set, lines, rows, cols));
    };

    @Override
    public String part2(String input) {
        List<String> lines = input.lines().toList();
        int rows = lines.size();
        int cols = lines.get(0).length();
        Set<Pair<Integer>> set = populateSet(lines, rows, cols);
        List<Pair<Integer>> pairList = makePairList(set);

        return Integer.toString(traverseRotateAndCount(pairList, set));
    };

}
