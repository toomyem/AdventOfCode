import std/os/path
import std/os/file

pub fun get-puzzle(nr: int): io string
  val fname = "../inputs/input" ++ nr.show.pad-left(2, '0') ++ ".txt"
  read-text-file(path(fname))

pub type int-map<a>
  Leaf
  Node(left: int-map<a>, key: int, value: a, right: int-map<a>)

pub fun lookup(m: int-map<a>, k: int): maybe<a>
  match m
    Leaf -> Nothing
    Node(l, kx, v, r) ->
      if k < kx then l.lookup(k)
      elif k > kx then r.lookup(k)
      else Just(v)

pub fun insert(m: int-map<a>, k: int, v: a): int-map<a>
  match m
    Leaf -> Node(Leaf, k, v, Leaf)
    Node(l, kx, vx, r) ->
      if k < kx then Node(l.insert(k, v), kx, vx, r)
      elif k > kx then Node(l, kx, vx, r.insert(k, v))
      else Node(l, k, v, r)

fun merge(xs, ys, lt)
  match xs
    Nil -> ys
    Cons(x, xrest) -> match ys
      Nil -> xs
      Cons(y, yrest) ->
        if lt(x, y) then Cons(x, merge(xrest, ys, lt))
        else Cons(y, merge(xs, yrest, lt))

pub fun to-list(m: int-map<a>): list<(int, a)>
  match m
    Leaf -> []
    Node(l, k, v, r) -> l.to-list ++ Cons((k, v), r.to-list)

pub fun sort-by(xs, lt)
  val n = xs.list/length
  if n <= 1 then xs
  else
    val (l, r) = xs.split(n / 2)
    merge(l.sort-by(lt), r.sort-by(lt), lt)
