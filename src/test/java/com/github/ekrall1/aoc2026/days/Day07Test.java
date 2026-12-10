package com.github.ekrall1.aoc2026.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class Day07Test {
    private final Day07 day = new Day07();

    @Test
    void part1MatchesExample() throws IOException {
        try (var sample = Day07Test.class.getResourceAsStream("/day07.txt")) {
            assertNotNull(sample, "Missing test fixture /day07.txt");
            String input = new String(sample.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("10185,13797", day.part1(input));
        }
    }

    @Test
    void part2UsesBothMidpointRulesToFindX() {
        String input = """
                M is between X and U
                A is at 10,-7
                G is +0,-0 from H
                M is between A and U
                """;
        assertEquals("10,-7", day.part2(input));
    }
}
