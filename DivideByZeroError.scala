object DivideDemo extends App {
  val numbers = List(10, 0, 5)

  for (n <- numbers) {
    // This will crash when n == 0
    val result = 100 / n
    println(s"100 / $n = $result")
  }
}
