package lakehouse.architecture

import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions.{lit, spark_partition_id}

object Main {
  def main(args: Array[String]): Unit = {
    val outputPath = args.headOption.filter(_.nonEmpty).getOrElse("/opt/spark-data/smoke-output")

    val spark = SparkSession
      .builder()
      .appName("lakehouse-architecture-smoke-test")
      .getOrCreate()

    try {
      spark.sparkContext.setLogLevel("WARN")

      val rows = spark.range(0, 1000).repartition(4)
      val inputCount = rows.count()

      val partitionCounts = rows
        .groupBy(spark_partition_id().as("partition_id"))
        .count()
        .orderBy("partition_id")

      println(s"Spark master: ${spark.sparkContext.master}")
      println(s"Input rows: $inputCount")
      partitionCounts.show(truncate = false)

      rows
        .withColumn("batch_id", lit("spark-standalone-smoke"))
        .write
        .mode("overwrite")
        .parquet(outputPath)

      val writtenCount = spark.read.parquet(outputPath).count()
      println(s"Wrote $writtenCount rows to $outputPath")
    } finally {
      spark.stop()
    }
  }
}
