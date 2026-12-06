package day01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 {
    public static int part1(String filepath) throws Exception {
        List<String> lines = Files.readAllLines(Path.of(filepath));
        List<Integer> itemIdsSorted = processInput(lines, true);
        return itemIdsSorted.get(0) * itemIdsSorted.get(1) * itemIdsSorted.get(2);
    }

    public static int part2(String filepath) throws Exception {
        List<String> lines = Files.readAllLines(Path.of(filepath));
        List<Integer> itemIdsSorted = processInput(lines, false);
        return itemIdsSorted.get(0) * itemIdsSorted.get(1) * itemIdsSorted.get(2);
    }

    /**
     * each line carries an item id, we want to find most frequent ids.
     *
     * we want to map a frequency map of items
     * then sort by most frequent
     * then take top 3.
     */
    private static List<Integer> processInput(List<String> crates, boolean mostCommon) {
        Map<Integer, Integer> freqs = new HashMap<>();

        for(String crate : crates) {
            freqs.compute(Integer.valueOf(crate), (key, val) -> {
               if(val == null) {
                   return 1;
               } else {
                   return val + 1;
               }
            });
        }


        return freqs.entrySet()
                .stream()
                .sorted((a,b) -> {
                    if(mostCommon) {
                      return  b.getValue() - a.getValue();
                    } else {
                        return a.getValue() - b.getValue();
                    }
                })
                .map(Map.Entry::getKey)
                .toList();
    }
}
