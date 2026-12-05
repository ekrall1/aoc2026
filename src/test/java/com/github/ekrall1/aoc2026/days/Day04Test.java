package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day04Test {
    private final Day04 day = new Day04();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day04.txt")) {
            assertNotNull(sample, "Missing test fixture /day04.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("31", day.part1(input));
        }
    }

    @Test
    void part2StartsAsNotImplemented() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day04.txt")) {
            assertNotNull(sample, "Missing test fixture /day04.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("16", day.part2(input));
        }
    }
}
