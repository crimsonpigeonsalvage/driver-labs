class SimpleParser(state: Int = 79) {
  def load(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 79) % 997
    }
    acc
  }
}

object App extends App {
  println(new SimpleParser().load(79))
}
