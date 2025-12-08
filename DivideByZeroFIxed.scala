object DivideDemoFixed extends App {
  val numbers = List(10, 0, 5)
  for (n <- numbers) {
    if (n == 0) {
      println("Cannot divide by zero.")
    } else {
      val result = 100 / n
      println(s"100 / $n = $result")
    }
  }
}
