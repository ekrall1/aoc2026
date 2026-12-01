package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day01Test {
    private final Day01 day = new Day01();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day01Test.class.getResourceAsStream("/day01.txt")) {
            assertNotNull(sample, "Missing test fixture /day01.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("186276", day.part1(input));
        }
    }

    @Test
    void part2StartsAsNotImplemented() throws IOException {
        try (var sample = Day01Test.class.getResourceAsStream("/day01.txt")) {
            assertNotNull(sample, "Missing test fixture /day01.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("193050", day.part2(input));
        }
    }
}

