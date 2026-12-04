import utils.Day;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import static utils.Logger.info;

class Day01 implements Day {
  public void solve() throws IOException {
    BufferedReader reader = new BufferedReader(new FileReader("inputs/input01.txt"));
    var numbers = reader.readAllLines().stream()
            .mapToInt(Integer::valueOf)
            .toArray();
    var map = new HashMap<Integer, Integer>();
    for (int n : numbers) {
      map.put(n, map.getOrDefault(n, 0) + 1);
    }
    var mostCommon3 = map.entrySet().stream()
            .sorted((a, b) -> b.getValue() - a.getValue())
            .limit(3)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    var leastCommon3 = map.entrySet().stream()
            .sorted(Comparator.comparingInt(Map.Entry::getValue))
            .limit(3)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    var result1 = mostCommon3[0] * mostCommon3[1] * mostCommon3[2];
    var result2 = leastCommon3[0] * leastCommon3[1] * leastCommon3[2];
    info("Part 1: " + result1);
    info("Part 2: " + result2);
  }
}