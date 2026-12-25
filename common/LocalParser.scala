class RemoteMonitor(state: Int = 83) {
  def flush(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 83) % 997
    }
    total
  }
}

object App extends App {
  println(new RemoteMonitor().flush(83))
}
