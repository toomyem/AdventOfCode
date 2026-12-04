import argv
import day01
import gladvent
import gleam/io

pub fn main() -> Nil {
  gladvent.run()
  let args = argv.load().arguments

  case args {
    [] -> io.println("Usage: ./prog <day>")
    ["1"] -> day01.solve()
    [n] -> io.println("Invalid day: " <> n)
    _ -> io.println("Unknown arguments")
  }
}
