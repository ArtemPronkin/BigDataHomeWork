import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import java.io.ByteArrayOutputStream
import java.time.LocalDate

class MainSpec extends AnyFunSuite with Matchers {
  test("calculates the next 15 palindromic dates in yyyy-mm-dd format") {
    val dates = Main.nextPalindromicDates(LocalDate.of(2026, 5, 9), 15)

    dates.map(_.toString) shouldBe Seq(
      "2030-03-02",
      "2040-04-02",
      "2050-05-02",
      "2060-06-02",
      "2070-07-02",
      "2080-08-02",
      "2090-09-02",
      "2101-10-12",
      "2110-01-12",
      "2111-11-12",
      "2120-02-12",
      "2121-12-12",
      "2130-03-12",
      "2140-04-12",
      "2150-05-12"
    )
  }

  test("does not include the start date itself") {
    val dates = Main.nextPalindromicDates(LocalDate.of(2030, 3, 2), 3)

    dates.map(_.toString) shouldBe Seq(
      "2040-04-02",
      "2050-05-02",
      "2060-06-02"
    )
  }

  test("skips reversed years that do not form real calendar dates") {
    val dates = Main.nextPalindromicDates(LocalDate.of(1999, 12, 31), 2)

    dates.map(_.toString) shouldBe Seq(
      "2001-10-02",
      "2010-01-02",
    )
  }

  test("prints 15 dates when a start date argument is provided") {
    val output = new ByteArrayOutputStream()

    Console.withOut(output) {
      Main.main(Array("2026-05-09"))
    }

    val lines = output.toString.linesIterator.toSeq

    lines should have size 15

    lines.last shouldBe "2150-05-12"
  }
}
