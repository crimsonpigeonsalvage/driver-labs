class LiteCache(state: Int = 17) {
  def collect(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 17) % 997
    }
    value
  }
}

object App extends App {
  println(new LiteCache().collect(17))
}
