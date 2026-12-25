class SharedProcessor(state: Int = 73) {
  def flush(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 73) % 997
    }
    value
  }
}

object App extends App {
  println(new SharedProcessor().flush(73))
}
