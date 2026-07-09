object Practical9 {
  def main(args: Array[String]): Unit = {
    val data = List(Some(10.0), None, Some(20.0), Some(30.0), None)
    val valid = data.flatten
    val mean = valid.sum / valid.size

    val filled = data.map(_.getOrElse(mean))
    println(s"Original: $data")
    println(s"Filled: $filled")
  }
}
