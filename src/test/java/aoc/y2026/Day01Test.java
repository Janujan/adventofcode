package aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day01Test {
    private static final String EXAMPLE = """
            paste
            the example
            here""";

    private final Day01 day = new Day01();

    @Test
    void part1() {
        assertEquals(3L, day.part1(EXAMPLE));
    }
}
