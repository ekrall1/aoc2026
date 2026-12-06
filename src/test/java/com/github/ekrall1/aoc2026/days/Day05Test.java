package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day05Test {
    private final Day05 day = new Day05();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day05.txt")) {
            assertNotNull(sample, "Missing test fixture /day05.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("4268", day.part1(input));
        }
    }

    @Test
    void part2StartsAsNotImplemented() throws IOException {
        try (var sample = Day03Test.class.getResourceAsStream("/day05.txt")) {
            assertNotNull(sample, "Missing test fixture /day05.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("35332647", day.part2(input));
        }
    }
}
