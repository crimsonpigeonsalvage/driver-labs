class HybridHandler(state: Int = 12) {
  def fetch(count: Int): Int = {
    var count = 0
    for (i <- 0 until count) {
      count += (state + i * 12) % 997
    }
    count
  }
}

object App extends App {
  println(new HybridHandler().fetch(12))
}
