package week12.exercises.task1

object CoinTurnConsole extends App{

  def ReadLine: IO[String] = IO { scala.io.StdIn.readLine() }
  def PrintLine(msg: String): IO[Unit] = IO { println(msg) }

}