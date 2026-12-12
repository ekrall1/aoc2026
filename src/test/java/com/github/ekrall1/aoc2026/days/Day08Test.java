package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day08Test {
    private final Day08 day = new Day08();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day08Test.class.getResourceAsStream("/day08.txt")) {
            assertNotNull(sample, "Missing test fixture /day08.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("dceacbed", day.part1(input));
        }
    }

    @Test
    void part2MatchesExample() throws IOException {
        try (var sample = Day08Test.class.getResourceAsStream("/day08.txt")) {
            assertNotNull(sample, "Missing test fixture /day08.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("edebcaac", day.part2(input));
        }
    }
}
