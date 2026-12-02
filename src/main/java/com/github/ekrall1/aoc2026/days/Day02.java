package com.github.ekrall1.aoc2026.days;

import java.util.HashMap;
import java.util.Map;

public final class Day02 implements Day {

    private char cur;

    private static final Map<Character, Integer> map = Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5);

    public char getCur() {
        return cur;
    }

    public void setCur(char c) {
        this.cur = c;
    }

    private int computeResult(String instructions) {
        setCur('r');
        int out = 0;

        for (char c : instructions.toCharArray()) {
            int nxtPos = map.get(c);
            int curPos = map.get(getCur());

            out += nxtPos == curPos ? 6 : Math.floorMod(nxtPos - curPos, 6);
            setCur(c);
        }

        return out;
    }

    private String rearrangeInstructions(String input) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : input.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        StringBuilder newInstructionsBuilder = new StringBuilder();

        for (char c : "rvbgyo".toCharArray()) {
            int curCount = map.getOrDefault(c, 0);
            newInstructionsBuilder.append(String.valueOf(c).repeat(curCount));
        }

        return newInstructionsBuilder.toString();
    }

    @Override
    public String part1(String input) {

        setCur('r');
        int out = computeResult(input);

        return Integer.toString(out);
    }

    @Override
    public String part2(String input) {

        String newInstructions = rearrangeInstructions(input);
        setCur('r');
        int out = computeResult(newInstructions);

        return Integer.toString(out);
    }
}
