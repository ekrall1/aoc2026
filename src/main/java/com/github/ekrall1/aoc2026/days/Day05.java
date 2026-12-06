package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public final class Day05 implements Day {

    private Long computeNewDisplay(Long display, String buttons) {

        if (buttons.equals(""))
            return 0L;

        String cur = buttons.trim().replaceAll("[\\[\\]]", "");

        Long newDisplay = switch (cur) {
            case String s when s.matches("^[0-9]+$") ->
                display == 0L ? Long.valueOf(s) : Long.valueOf(Long.toString(display) + s);
            case String s when s.matches("^\\*(\\d+)$") -> Long.valueOf(s.split("\\*")[1]) * display;
            case String s when s.matches("^\\/(\\d+)$") ->
                s.split("\\/")[1].equals("0") ? 0L : Math.floorDiv(display, Long.valueOf(s.split("\\/")[1]));
            case String s when s.matches("^(\\d+)->(\\d+)$") ->
                Long.valueOf(Long.toString(display).replaceAll(s.split("\\->")[0], s.split("\\->")[1]));
            case String s when s.matches("^oct$") -> Long.parseLong(Long.toOctalString(display));
            case String s when s.matches("^bksp$") -> {
                String displayStr = Long.toString(display);
                String displayStrSub = displayStr.substring(0, displayStr.length() - 1);
                if (displayStrSub.equals(""))
                    yield 0L;
                yield Long.parseLong(displayStrSub);
            }
            default -> 0L;
        };
        if (String.valueOf(newDisplay).length() > 4)
            newDisplay = display;
        return newDisplay;
    }

    private Long dfs(String startNode, String[] choices, boolean unlimitedPresses) {

        Set<String> visited = new HashSet<>();
        Set<Long> displayValues = new HashSet<>();
        Deque<long[]> stack = new ArrayDeque<>();

        stack.push(new long[] { 0L, 0L }); // {display, presses}

        while (!stack.isEmpty()) {
            long[] cur = stack.pop();
            long display = cur[0];
            long presses = cur[1];
            String key = unlimitedPresses ? String.valueOf(display) : display + "," + presses;

            if (!visited.contains(key)) {
                visited.add(key);
                displayValues.add(display);

                if (presses < 3 || unlimitedPresses) {
                    for (String choice : choices) {
                        long nextDisplay = computeNewDisplay(display, choice);
                        stack.push(new long[] { nextDisplay, presses + 1 });
                    }
                }
            }
        }
        return displayValues.stream().mapToLong(Long::longValue).sum();
    }

    @Override
    public String part1(String input) {
        String cleanInput = input.replaceAll("[\\[\\]]", "").trim();
        String[] buttonChoices = cleanInput.trim().split("\\s+");
        return String.valueOf(dfs("", buttonChoices, false));
    }

    @Override
    public String part2(String input) {
        String cleanInput = input.replaceAll("[\\[\\]]", "").trim();
        String[] buttonChoices = cleanInput.trim().split("\\s+");
        return String.valueOf(dfs("", buttonChoices, true));
    }

}
