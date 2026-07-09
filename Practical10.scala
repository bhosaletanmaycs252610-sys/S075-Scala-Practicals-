case class Record(name: String, score: Double)

object Practical10 {
  def main(args: Array[String]): Unit = {
    val dataset = List(
      Record("Alice", 45.0),
      Record("Bob", 72.0),
      Record("Charlie", 88.0),
      Record("David", 60.0)
    )

    val threshold = 70.0
    val filtered = dataset.filter(_.score > threshold)

    println(s"Filtered rows: $filtered")
  }
}
