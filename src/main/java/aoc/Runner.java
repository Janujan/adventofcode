package aoc;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Usage: ./gradlew run --args="<day> [year]"
 * Reads inputs/<year>/dayNN.txt and runs aoc.y<year>.DayNN.
 */
public final class Runner {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: ./gradlew run --args=\"<day> [year]\"");
            System.exit(1);
        }
        int day = Integer.parseInt(args[0]);
        int year = args.length > 1 ? Integer.parseInt(args[1]) : 2026;
        String dd = String.format("%02d", day);

        Day solution = (Day) Class.forName("aoc.y" + year + ".Day" + dd)
                .getDeclaredConstructor().newInstance();

        Path inputPath = Path.of("inputs", String.valueOf(year), "day" + dd + ".txt");
        if (!Files.exists(inputPath)) {
            System.err.println("Missing input: " + inputPath.toAbsolutePath());
            System.exit(1);
        }
        String input = Files.readString(inputPath).stripTrailing();

        time("Part 1", () -> solution.part1(input));
        time("Part 2", () -> solution.part2(input));
    }

    private static void time(String label, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object result = part.get();
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%s: %s  (%d ms)%n", label, result, ms);
    }
}
