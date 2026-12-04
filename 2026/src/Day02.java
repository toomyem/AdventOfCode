import utils.Day;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static utils.Logger.info;

class Day02 implements Day {
  public void solve() throws IOException {
    BufferedReader reader = new BufferedReader(new FileReader("inputs/input02.txt"));
    var program = reader.readLine();

    var result1 = travel1(program);
    var result2 = travel2(program);
    info("Part 1: " + result1);
    info("Part 2: " + result2);
  }

  static int travel1(String program) {
    var waypoints = "roygbv"; // roygbvroygbv
    var result = 0;
    var i = 0;
    for (var c : program.toCharArray()) {
      var n = (waypoints + waypoints).indexOf(c, i + 1);
      result += n - i;
      i = (n % waypoints.length());
    }
    return result;
  }

  static int travel2(String program) {
    var waypoints = "roygbv"; // roygbvroygbv
    var i = 0;
    var moves = new ArrayList<>(program.chars().mapToObj(c -> (char) c).toList());
    var result = 0;
    while (!moves.isEmpty()) {
      var unique = moves.stream().distinct().toList();
      var c = findBestMove(i, unique, waypoints);
      moves.remove(c);
      var n = (waypoints + waypoints).indexOf(c, i + 1);
      result += n - i;
      i = (n % waypoints.length());
    }
    return result;
  }

  static Character findBestMove(int i, List<Character> moves, String waypoints) {
    var bestDistance = 0;
    var best = ' ';
    for (var move : moves) {
      var n = (waypoints + waypoints).indexOf(move, i + 1);
      var d = n - i;
      if (d > bestDistance) {
        bestDistance = d;
        best = move;
      }
    }
    return best;
  }
}