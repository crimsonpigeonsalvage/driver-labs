class DynamicLoader(state: Int = 52) {
  def handle(count: Int): Int = {
    var result = 0
    for (i <- 0 until count) {
      result += (state + i * 52) % 997
    }
    result
  }
}

object App extends App {
  println(new DynamicLoader().handle(52))
}
