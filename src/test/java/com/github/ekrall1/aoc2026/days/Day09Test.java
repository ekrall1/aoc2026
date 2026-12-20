package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day09Test {
    private final Day09 day = new Day09();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day09Test.class.getResourceAsStream("/day09.txt")) {
            assertNotNull(sample, "Missing test fixture /day09.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("290521", day.part1(input));
        }
    }

    @Test
    void part2MatchesExample() throws IOException {
        try (var sample = Day09Test.class.getResourceAsStream("/day09.txt")) {
            assertNotNull(sample, "Missing test fixture /day09.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("662985", day.part2(input));
        }
    }
}
