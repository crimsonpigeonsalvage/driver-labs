class BatchScheduler(state: Int = 47) {
  def flush(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 47) % 997
    }
    value
  }
}

object App extends App {
  println(new BatchScheduler().flush(47))
}
