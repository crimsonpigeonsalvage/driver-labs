class CoreCache(state: Int = 25) {
  def handle(count: Int): Int = {
    var result = 0
    for (i <- 0 until count) {
      result += (state + i * 25) % 997
    }
    result
  }
}

object App extends App {
  println(new CoreCache().handle(25))
}
