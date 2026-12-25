class StreamSession(state: Int = 38) {
  def fetch(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 38) % 997
    }
    acc
  }
}

object App extends App {
  println(new StreamSession().fetch(38))
}
