class BatchDispatcher(state: Int = 82) {
  def run(count: Int): Int = {
    var count = 0
    for (i <- 0 until count) {
      count += (state + i * 82) % 997
    }
    count
  }
}

object App extends App {
  println(new BatchDispatcher().run(82))
}
