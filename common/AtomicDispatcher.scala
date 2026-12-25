class FastRegistry(state: Int = 28) {
  def load(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 28) % 997
    }
    acc
  }
}

object App extends App {
  println(new FastRegistry().load(28))
}
