package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public final class Day05 implements Day {

    private Long computeNewDisplay(String buttons) {

        if (buttons.equals(""))
            return 0L;

        String cleanButtons = buttons.trim().replaceAll("[\\[\\]]", "");
        String[] buttonList = cleanButtons.split("\\s+");
        Long display = 0L;

        for (int i = 0; i < buttonList.length; i++) {
            String cur = buttonList[i];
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
            display = newDisplay;
        }
        return display;
    }

    private Long dfs(String startNode, String[] choices) {

        Set<String> visited = new HashSet<>();
        Set<Long> displayValues = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {
            String cur = stack.pop();

            if (!visited.contains(cur)) {
                visited.add(cur);
                displayValues.add(computeNewDisplay(cur));
                int count = cur.trim().isEmpty() ? 0 : cur.trim().split("\\s+").length;
                if (count < 3) {
                    for (int i = 0; i < choices.length; i++) {
                        stack.push(cur + " " + choices[i]);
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
        return String.valueOf(dfs("", buttonChoices));
    }

    @Override
    public String part2(String input) {
        return "";
    }

}
