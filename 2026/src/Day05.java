import utils.Day;
import utils.Input;

import java.io.IOException;
import java.util.*;

import static utils.Logger.info;

interface Button {
  int apply(int value);
}

class Day05 implements Day {
  public void solve() throws IOException {
    var buttons = Arrays.stream(Input.readLine("inputs/input05.txt").split(" ")).map(this::toButton).toList();
    var results1 = new HashSet<Integer>();

    walk(0, 0, buttons, results1, false);
    var result1 = results1.stream().mapToInt(x -> x).sum();

    var results2 = new HashSet<Integer>();
    walk(0, 4, buttons, results2, true);
    var result2 = results2.stream().mapToInt(x -> x).sum();

    info("Part 1: " + result1);
    info("Part 2: " + result2);
  }

  private void walk(int value, int level, List<Button> buttons, Set<Integer> results, boolean cut) {
    if (!results.add(value) && cut) {
      return;
    }
    if (level == 3) {
      return;
    }
    for (var b : buttons) {
      var v = b.apply(value);
      if (v > 9999) {
        continue;
      }
      walk(v, level + 1, buttons, results, cut);
    }
  }

  private Button toButton(String value) {
    var v = value.replaceAll("[\\[\\]]", "");
    if (v.startsWith("*")) {
      return new ButtonMult(Integer.parseInt(v.substring(1)));
    }
    if (v.startsWith("/")) {
      return new ButtonDiv(Integer.parseInt(v.substring(1)));
    }
    if (v.contains("->")) {
      var ns = v.split("->");
      return new ButtonReplace(Integer.parseInt(ns[0]), Integer.parseInt(ns[1]));
    }
    if (v.equals("oct")) {
      return new ButtonOct();
    }
    if (v.equals("bksp")) {
      return new ButtonBack();
    }
    return new ButtonAppend(Integer.parseInt(v));
  }
}

class ButtonAppend implements Button {
  private final int n;
  ButtonAppend(int n) {
    this.n = n;
  }

  @Override
  public int apply(int value) {
    return value * 10 + n;
  }

  @Override
  public String toString() {
    return "[" + n + "]";
  }
}

class ButtonMult implements Button {
  private final int n;
  ButtonMult(int n) {
    this.n = n;
  }

  @Override
  public int apply(int value) {
    return value * n;
  }

  @Override
  public String toString() {
    return "[*" + n + "]";
  }
}

class ButtonDiv implements Button {
  private final int n;
  ButtonDiv(int n) {
    this.n = n;
  }

  @Override
  public int apply(int value) {
    return value / n;
  }

  @Override
  public String toString() {
    return "[/" + n + "]";
  }
}

class ButtonReplace implements Button {
  private final String from;
  private final String to;

  ButtonReplace(int from, int to) {
    this.from = String.valueOf(from);
    this.to = String.valueOf(to);
  }

  @Override
  public int apply(int value) {
    return Integer.parseInt(String.valueOf(value).replace(from, to));
  }

  @Override
  public String toString() {
    return "[" + from + "->" + to + "]";
  }
}

class ButtonOct implements Button {
  @Override
  public int apply(int value) {
    return Integer.parseInt(Integer.toString(value, 8));
  }

  @Override
  public String toString() {
    return "[oct]";
  }
}

class ButtonBack implements Button {
  @Override
  public int apply(int value) {
    return value / 10;
  }

  @Override
  public String toString() {
    return "[bksp]";
  }
}
