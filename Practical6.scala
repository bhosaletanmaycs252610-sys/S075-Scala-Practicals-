import breeze.linalg._
import breeze.numerics._

object Practical6 {
  def main(args: Array[String]): Unit = {
    val mat = DenseMatrix(
      (1.0, 2.0, 3.0),
      (4.0, 5.0, 6.0),
      (7.0, 8.0, 9.0)
    )

    println(s"Original Matrix:\n$mat")

    val subMat = mat(0 to 1, 1 to 2)
    println(s"Sub-matrix:\n$subMat")

    val rowSums = sum(subMat(::, *))
    val colSums = sum(subMat(*, ::))

    println(s"Row sums: $rowSums")
    println(s"Column sums: $colSums")
  }
}
