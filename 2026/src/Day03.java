import utils.Day;
import utils.Input;
import utils.Pos;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.function.BiFunction;

import static utils.Logger.info;

class Day03 implements Day {
  public void solve() throws IOException {
    var lines = Input.readAllLines("inputs/input03.txt");
    var board = createBoard(lines);

    var result1 = board.stream().mapToInt(p -> countRectangles(board, p, this::straight)).sum();
    var result2 = board.stream().mapToInt(p -> countRectangles(board, p, this::rotated)).sum();

    info("Part 1: " + result1);
    info("Part 2: " + result2);
  }

  HashSet<Pos> createBoard(List<String> lines) throws IOException {
    var board = new HashSet<Pos>();
    var y = 0;
    for (var line : lines) {
      var x = line.indexOf('#');
      while (x >= 0) {
        board.add(new Pos(x, y));
        x = line.indexOf('#', x + 1);
      }
      y++;
    }
    return board;
  }

  boolean isRectangle(HashSet<Pos> board, Pos p1, Pos p2) {
    var dx = p2.x() - p1.x();
    var dy = p2.y() - p1.y();
    var p3 = new Pos(p2.x() - dy, p2.y() + dx);
    var p4 = new Pos(p1.x() - dy, p1.y() + dx);
    return board.contains(p3) && board.contains(p4);
  }

  int countRectangles(HashSet<Pos> board, Pos p, BiFunction<HashSet<Pos>, Pos, List<Pos>> candidatesSupplier) {
    return (int) candidatesSupplier.apply(board, p).stream().filter(pos -> isRectangle(board, p, pos)).count();
  }

  List<Pos> straight(HashSet<Pos> board, Pos p) {
    return board.stream().filter(pos -> pos.x() > p.x() && pos.y() == p.y()).toList();
  }

  List<Pos> rotated(HashSet<Pos> board, Pos p) {
    return board.stream().filter(pos -> pos.x() > p.x() && pos.y() >= p.y()).toList();
  }
}
