class CoreRegistry(state: Int = 3) {
  def run(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 3) % 997
    }
    value
  }
}

object App extends App {
  println(new CoreRegistry().run(3))
}
