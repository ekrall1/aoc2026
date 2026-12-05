package com.github.ekrall1.aoc2026.days;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class Day04 implements Day {

    private int getMinInstruction(String line) throws IllegalArgumentException {
        int minLength = -1;

        for (minLength = 1; minLength < line.length(); minLength++) {
            boolean valid = true;
            for (int j = 0; j < line.length(); j++) {
                Set<Character> candidate = new HashSet<>();
                for (int k = j; k < line.length(); k += minLength) {
                    candidate.add(line.charAt(k));
                }
                candidate.remove('?');
                if (candidate.size() > 1) {
                    valid = false;
                    break;
                }
                ;
            }
            if (valid)
                return minLength;
        }

        if (minLength < 1) {
            throw new IllegalArgumentException("invalid input. no solution could be computed.");
        }

        return minLength;
    }

    @Override
    public String part1(String input) {

        int total = 0;
        List<String> lines = input.lines().toList();
        for (int i = 0; i < lines.size(); i++) {
            total += getMinInstruction(lines.get(i));
        }
        return String.valueOf(total);
    };

    @Override
    public String part2(String input) {
        return "";
    };

}
