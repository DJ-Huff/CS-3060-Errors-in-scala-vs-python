object IndexDemo extends App {
  val letters = Vector("a", "b", "c")  // indices: 0, 1, 2
// loop goes up to three
  for (i <- 0 to 3) {
    println(s"Index $i: " + letters(i))
  }
}
