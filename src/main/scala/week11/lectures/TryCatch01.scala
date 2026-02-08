package week11.lectures

import java.io.FileReader // import package for reading file
import java.io.FileNotFoundException // import for exception FileNotFoundException
import java.io.IOException  // import for IOException

object TryCatch01 {

  def main(args: Array[String]): Unit = {
    println()

    try {
      val f = new FileReader("scala/week11/lectures/input")
      val a = 10 / 5  // 10 / 0

      val array1 = Array(10)
      println(array1(11))

    }
    catch {
      case e: FileNotFoundException => println("File is not Found - Exception Received")
      case e: IOException => println("Error while reading file - Exception Received")
      case e: ArithmeticException => println("DivideByZero - Exception Received " + e.getMessage)
      case e: ArrayIndexOutOfBoundsException => println("ArrayIndexOutOfBoundsException - Exception Received " + e.getMessage)
      case _: Exception => println("It will catch all unhandled exception ")
    }
    finally {
      println("It will always be executed irrespective of Exception or not")
    }

    /*
    try {
      val f = new FileReader("scala/week11/lectures/input")
      val a = 10 / 0
    }
    catch {
      case e: FileNotFoundException => {
        println("File is not Found - Exception Received")
      }
      case e: IOException => {
        println("Error while reading file - Exception Received")
      }
      case e: ArithmeticException => {
        println("DivideByZero - Exception Received")
      }
      case e: ArrayIndexOutOfBoundsException => {
        println("ArrayIndexOutOfBoundsException - Exception Received " + e.getMessage)
      }
      case _: Exception => {
        println("It will catch all unhandled exception - Exception Received")
      }
    } finally {
      println("It will always be executed irrespective of Exception or not")
    }
    */

  }

}
