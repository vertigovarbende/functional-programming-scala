package week12.exercises.task2

object CoinTurnConsole extends App{
  def ReadLine: IO[String] = IO { scala.io.StdIn.readLine() }
  def PrintLine(msg: String): IO[Unit] = IO { println(msg) }
  def convert(s: String) = s match {
    case "c" => "Coin"
    case "t" => "Turn"
    case _ => "Invalid Character"
  }

  def inputoutput: IO[Unit] = for {
    _ <- PrintLine("Enter c (Coin) or t (Turn) or q (Quit): ")
    d <- ReadLine
    _ <- if (d == "q") PrintLine(d)
    else for {
      _ <- PrintLine(convert(d))
      _ <- inputoutput
    } yield ()
  } yield ()

  inputoutput.run
}