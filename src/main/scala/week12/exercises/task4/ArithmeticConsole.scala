package week12.exercises.task4

import week12.exercises.task1.IO

object ArithmeticConsole extends App{
  def ReadLine: IO[String] = IO { scala.io.StdIn.readLine() }
  def PrintLine(msg: String): IO[Unit] = IO { println(msg) }

  def toInt(s: String): Int = {
    try {
      s.toInt
    } catch {
      case e: NumberFormatException => 0
    }
  }

  def checkOperation(s: String): String = s match {
    case "+" => s
    case "-" => s
    case "*" => s
    case _ => " "
  }

  def parseInput(s: String):(String, Int) = {
    val arr = s.split(' ')
    arr match {
      case Array(s1, s2) => (checkOperation(s1), toInt(s2))
      case _ => (" ", 0)
    }
  }

  def inputoutput: IO[Unit] = for {
    _ <- PrintLine("Enter a arithmetic operation and an integer number: ")
    d <- ReadLine.map(parseInput)
    _ <- PrintLine("operation: " + d._1)
    _ <- PrintLine("number: " + d._2)
    _ <- inputoutput
  } yield ()

  inputoutput.run

}