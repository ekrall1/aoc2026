package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

public class Day11Test {
    private final Day11 day = new Day11();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day11Test.class.getResourceAsStream("/day11.txt")) {
            assertNotNull(sample, "Missing test fixture /day11.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("3545", day.part1(input));
        }
    }

    @Test
    void part2MatchesExample() throws IOException {
        try (var sample = Day11Test.class.getResourceAsStream("/day11.txt")) {
            assertNotNull(sample, "Missing test fixture /day11.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("", day.part2(input));
        } 
    }
}
