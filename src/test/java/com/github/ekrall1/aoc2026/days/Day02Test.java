package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day02Test {
    private final Day02 day = new Day02();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day02Test.class.getResourceAsStream("/day02.txt")) {
            assertNotNull(sample, "Missing test fixture /day02.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("Not implemented yet", day.part1(input));
        }
    }

    @Test
    void part2StartsAsNotImplemented() throws IOException {
        try (var sample = Day02Test.class.getResourceAsStream("/day02.txt")) {
            assertNotNull(sample, "Missing test fixture /day02.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("Not implemented yet", day.part2(input));
        }
    }
}

