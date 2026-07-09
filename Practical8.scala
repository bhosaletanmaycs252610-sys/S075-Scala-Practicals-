import com.github.tototoshi.csv._
import java.io.File

object Practical8 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(new File("data.csv"))
    val rows = reader.allWithHeaders()
    reader.close()

    val numericCols = rows.head.keys.filter(col =>
      rows.forall(r => r(col).matches("""\d+(\.\d+)?"""))
    )

    numericCols.foreach { col =>
      val values = rows.map(r => r(col).toDouble)
      val mean = values.sum / values.size
      val variance = values.map(x => math.pow(x - mean, 2)).sum / values.size
      val stdDev = math.sqrt(variance)

      println(s"Column: $col → Mean=$mean, Variance=$variance, StdDev=$stdDev")
    }
  }
}
