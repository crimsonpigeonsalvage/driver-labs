class DynamicClient(state: Int = 86) {
  def handle(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 86) % 997
    }
    value
  }
}

object App extends App {
  println(new DynamicClient().handle(86))
}
