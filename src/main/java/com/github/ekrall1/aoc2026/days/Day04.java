package com.github.ekrall1.aoc2026.days;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class Day04 implements Day {

    private int getMinInstruction(String line) {
        int minLength = 1;

        for (int j = 0; j < minLength; j++) {
            Set<Character> candidate = new HashSet<>();
            for (int k = j; k < line.length(); k += minLength) {
                candidate.add(line.charAt(k));
            }
            candidate.remove('?');
            if (candidate.size() > 1) {
                j = -1; // restart
                minLength++;
            }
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
        String line = input.strip().replaceAll("\\R", "");
        return String.valueOf(getMinInstruction(line));
    };

}
