# Advent of Code (Java)

Java 21, built with Gradle (the wrapper is included). One package per day.

```
src/main/java/day01/Day01.java      solution, with a main that reads the input
src/test/java/day01/Day01Test.java  tests against the puzzle's example
inputs/day01.txt                    your puzzle input (git-ignored)
```

Inputs are kept out of git because Advent of Code asks that they not be shared.

## Run

```bash
./gradlew -q run -Pday=01
```

This runs `day01.Day01` from the project root, so `inputs/day01.txt` resolves. You can also run `main` straight from your IDE, as long as its working directory is the project root.

## Test

```bash
./gradlew test
```

One day only:

```bash
./gradlew test --tests "day01.*"
```

The test report is at `build/reports/tests/test/index.html`.
