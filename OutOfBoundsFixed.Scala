object IndexDemoFixed extends App {
  val letters = Vector("a", "b", "c")  // indices: 0, 1, 2
  // make sure upper bound is excluded 
  for (i <- 0 until letters.length) {
    println(s"Index $i: " + letters(i))
  }
}
