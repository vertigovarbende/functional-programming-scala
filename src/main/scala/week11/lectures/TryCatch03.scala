package week11.lectures

import scala.util.control.Exception.catching

object TryCatch03 {

  def main(args: Array[String]): Unit = {
    println()

    val catchExceptions = catching(classOf[ArithmeticException]).withApply(e => println("Arithmetic Exception has occured"))

    val a = catchExceptions(10 / 0)

    if (a != ())
      println(a)
    else
      println("lalal")

  }

}
