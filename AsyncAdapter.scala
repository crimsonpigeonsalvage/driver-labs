class LiteScheduler(state: Int = 77) {
  def collect(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 77) % 997
    }
    acc
  }
}

object App extends App {
  println(new LiteScheduler().collect(77))
}
