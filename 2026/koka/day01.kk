import utils

fun mult(xs: list<(int, a)>): int
  xs.map(fn ((v, _)) v).foldl(1, fn (acc, v) acc * v)

fun main()
  val puzzle = get-puzzle(1)
  val numbers = puzzle.lines.filter-map(fn (line) line.trim.parse-int)
  val freq = numbers.foldl(Leaf, fn (acc, n) acc.insert(n, acc.lookup(n).default(0) + 1))
  val sorted = freq.to-list.sort-by(fn ((_, v1), (_, v2)) v1 > v2)
  val most-common3 = sorted.take(3).mult
  val least-common3 = sorted.reverse.take(3).mult
  println("Part 1: " ++ most-common3.show)
  println("Part 2: " ++ least-common3.show)
