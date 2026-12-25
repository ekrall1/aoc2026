package com.github.ekrall1.aoc2026.days;

import java.util.regex.Pattern;
import java.util.List;
import java.util.regex.Matcher;

public class Day11 implements Day {

    private static final Pattern PATTERN1 = Pattern
            .compile("^acc\\s+(?<op>\\+|\\-)\\s+(?<addend>-?\\d+)\\s+if\\s+acc\\s+(?<comp>\\<|\\>)\\s+(?<rhs>-?\\d+)");
    private static final Pattern PATTERN2 = Pattern
            .compile("^(?<addend>-?\\d+)\\s+(?<op>\\+|\\-)\\s+acc\\s+if\\s+acc\\s+(?<comp>\\<|\\>)\\s+(?<rhs>-?\\d+)");
    private static final Pattern PATTERN3 = Pattern.compile("^(?<addend>-?\\d+)\\s+(?<op>\\+|\\-)\\s+acc$");
    private static final Pattern PATTERN4 = Pattern.compile("^acc\\s+(?<op>\\+|\\-)\\s+(?<addend>-?\\d+)$");

    private long accumulatorFn(long acc, String inst) {

        Matcher pattern1 = PATTERN1.matcher(inst);
        Matcher pattern2 = PATTERN2.matcher(inst);
        Matcher pattern3 = PATTERN3.matcher(inst);
        Matcher pattern4 = PATTERN4.matcher(inst);

        return switch (inst) {
            case null -> 0L;
            case String _ when pattern1.matches() -> {
                String op = pattern1.group("op");
                long addend = Long.parseLong(pattern1.group("addend"));
                String comparator = pattern1.group("comp");
                long rhs = Long.parseLong(pattern1.group("rhs"));

                if ((comparator.equals(">") && acc > rhs) || (comparator.equals("<") && acc < rhs)) {
                    yield op.equals("-") ? acc - addend : acc + addend;
                }
                yield acc;
            }
            case String _ when pattern2.matches() -> {
                String op = pattern2.group("op");
                long addend = Long.parseLong(pattern2.group("addend"));
                String comparator = pattern2.group("comp");
                long rhs = Long.parseLong(pattern2.group("rhs"));

                if ((comparator.equals(">") && acc > rhs) || (comparator.equals("<") && acc < rhs)) {
                    yield op.equals("-") ? addend - acc : addend + acc;
                }
                yield acc;
            }
            case String _ when pattern3.matches() -> {
                String op = pattern3.group("op");
                long addend = Long.parseLong(pattern3.group("addend"));
                yield op.equals("-") ? addend - acc : addend + acc;
            }
            case String _ when pattern4.matches() -> {
                String op = pattern4.group("op");
                long addend = Long.parseLong(pattern4.group("addend"));
                yield op.equals("-") ? acc - addend : acc + addend;
            }
            default -> acc;
        };
    }

    @Override
    public String part1(String input) {
        long acc = 2026;

        List<String> lst = input.lines().toList();

        for (String line : lst) {
            var parts = line.split("=\\s");
            acc = accumulatorFn(acc, parts[1]);
        }
        return String.valueOf(acc);
    }

    @Override
    public String part2(String input) {
        return "";
    }
}
