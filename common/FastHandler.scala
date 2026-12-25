class SmartRegistry(state: Int = 51) {
  def sync(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 51) % 997
    }
    acc
  }
}

object App extends App {
  println(new SmartRegistry().sync(51))
}
