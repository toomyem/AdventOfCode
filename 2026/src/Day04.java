import utils.Day;
import utils.Input;

import java.io.IOException;
import java.util.Arrays;

import static utils.Logger.info;

class Day04 implements Day {
  public void solve() throws IOException {
    var lines = Input.readAllLines("inputs/input04.txt");

    var result1 = lines.stream().mapToInt(this::count).sum();
    var result2 = count(lines.stream().reduce("", (a, b) -> a + b));
    info("Part 1: " + result1);
    info("Part 2: " + result2);
  }

  boolean matches(char[] pattern, String line) {
    var i = 0;
    while (i < line.length()) {
      var j = i % pattern.length;
      if (line.charAt(i) == pattern[j]) {
        i++;
      } else if (line.charAt(i) == '?') {
        i++;
      } else if (pattern[j] == '?') {
        pattern[j] = line.charAt(i);
        i = 0;
      } else {
        return false;
      }
    }
    return true;
  }

  char[] split(String line) {
    var result = new char[line.length()];
    for (var i = 0; i < line.length(); i++) {
      result[i] = line.charAt(i);
    }
    return result;
  }

  int count(String line) {
    var pattern = split(line);
    var i = 1;
    while (i < line.length()) {
      if (matches(Arrays.copyOf(pattern, i), line)) {
        break;
      }
      i++;
    }
    return i;
  }
}
