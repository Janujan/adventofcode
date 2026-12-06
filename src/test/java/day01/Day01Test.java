package day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day01Test {
    @Test
    void part1()  throws Exception {
        String filepath = "inputs/day01.txt";
        assertEquals(183804900, Day01.part1(filepath));
    }

    @Test
    void part2() throws Exception {
        String filepath = "inputs/day01.txt";
        assertEquals(193050, Day01.part2(filepath));
    }
}
