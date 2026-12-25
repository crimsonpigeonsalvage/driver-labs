class SimpleProvider(state: Int = 72) {
  def run(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 72) % 997
    }
    value
  }
}

object App extends App {
  println(new SimpleProvider().run(72))
}
