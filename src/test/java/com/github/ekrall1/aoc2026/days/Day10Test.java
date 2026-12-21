package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

public class Day10Test {
    private final Day10 day = new Day10();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day10Test.class.getResourceAsStream("/day10.txt")) {
            assertNotNull(sample, "Missing test fixture /day10.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("48384", day.part1(input));
        }
    }

    @Test
    void part2MatchesExample() throws IOException {
        try (var sample = Day10Test.class.getResourceAsStream("/day10.txt")) {
            assertNotNull(sample, "Missing test fixture /day10.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("11424", day.part2(input));
        } 
    }
}
