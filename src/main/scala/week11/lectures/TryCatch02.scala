package week11.lectures

import scala.util.Try
import scala.util.Success
import scala.util.Failure

object TryCatch02 {

  def main(args: Array[String]): Unit = {
    println()

    val a = Try (10 / 5)

    a match {
      case Success(valueA) => println(valueA)
      case Failure(exceptionA) => println(exceptionA)
    }

    val b = Try(10 / 0)

    b match {
      case Success(valueB) => println(valueB)
      case Failure(exceptionB) => println(exceptionB)
    }

    val c = Try(10 / 0)

    c match {
      case Success(valueC) => println(valueC)
      case Failure(exceptionC) => errorHandlingFunction(exceptionC)
    }

  }

  def errorHandlingFunction(exception: Throwable) = {
    println(exception)
    if (exception.toString.equals("java.lang.ArithmeticException: / by zero"))
      println("hello, arithmetic exception had occured")
  }

}
