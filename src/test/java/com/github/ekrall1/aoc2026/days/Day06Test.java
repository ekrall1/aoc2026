package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day06Test {
    private final Day06 day = new Day06();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day06.txt")) {
            assertNotNull(sample, "Missing test fixture /day06.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("6", day.part1(input));
        }
    }

    @Test
    void part2StartsAsNotImplemented() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day06.txt")) {
            assertNotNull(sample, "Missing test fixture /day06.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("12,22", day.part2(input));
        }
    }
}
