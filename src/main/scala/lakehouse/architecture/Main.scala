package lakehouse.architecture

import org.apache.spark.sql.SparkSession

object Main {
  def main(args: Array[String]): Unit = {
    println("Hello, World!")

    val spark = SparkSession.builder()
  }
}