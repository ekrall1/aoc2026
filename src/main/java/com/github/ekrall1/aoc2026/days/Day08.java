package com.github.ekrall1.aoc2026.days;

import java.util.HashMap;
import java.util.Map;

public class Day08 implements Day {

    private static char getCharAt(String initial, long k) {
        long len = (long) initial.length();

        while (k > len) {
            long diff = k - len;
            long n = (long) Math.ceil((-1. + Math.sqrt(1. + 8. * diff)) / 2.);
            long offsetOfkWithinAppendedSubstring = k - (len + (n - 1) * n / 2);
            k = 2 * n - offsetOfkWithinAppendedSubstring;
        }

        return initial.charAt((int) (k-1));
    }

    private Map<String, String> getInputMap(String input) {
        Map<String, String> inputMap = new HashMap<>();
        input.lines().forEach(line -> {
            String[] parts = line.trim().split(":");
            inputMap.put(parts[0].trim(), parts[1].trim());
        });
        return inputMap;
    }

    @Override
    public String part1(String input) {

        Map<String, String> inputMap = getInputMap(input);

        String init = inputMap.get("Seed");
        long start = Long.valueOf(inputMap.get("Password start"));
        long len = Long.valueOf(inputMap.get("Password length"));

        StringBuilder pwd = new StringBuilder();

        for (long c=start; c<start+len; c++) {
            pwd.append(getCharAt(init, c));
        }

        return pwd.toString();
    }

    @Override
    public String part2(String input) {
        Map<String, String> inputMap = getInputMap(input);

        String init = inputMap.get("Seed");
        long start = Long.valueOf(inputMap.get("Password start")) + 100000000000000L;
        long len = Long.valueOf(inputMap.get("Password length"));

        StringBuilder pwd = new StringBuilder();

        for (long c=start; c<start+len; c++) {
            pwd.append(getCharAt(init, c));
        }
        return pwd.toString();
    }
}