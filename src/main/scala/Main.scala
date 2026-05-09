import java.time.LocalDate
import java.time.format.DateTimeFormatter

object Main {
  private val OutputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd")

  def main(args: Array[String]): Unit = {
    val startDate =
      if (args.nonEmpty) LocalDate.parse(args(0), OutputFormat)
      else LocalDate.now()

    nextPalindromicDates(startDate, 15).foreach { date =>
      println(date.format(OutputFormat))
    }
  }

  def nextPalindromicDates(after: LocalDate, count: Int): Seq[LocalDate] = {
    Iterator
      .from(after.getYear)
      .flatMap(palindromicDateForYear)
      .filter(_.isAfter(after))
      .take(count)
      .toSeq
  }

  private def palindromicDateForYear(year: Int): Option[LocalDate] = {
    val yyyy = f"$year%04d"
    val month = yyyy.substring(2, 4).reverse.toInt
    val day = yyyy.substring(0, 2).reverse.toInt

    try {
      Some(LocalDate.of(year, month, day))
    } catch {
      case _: java.time.DateTimeException => None
    }
  }
}
