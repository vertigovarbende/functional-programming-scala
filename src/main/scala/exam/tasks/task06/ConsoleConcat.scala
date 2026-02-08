package exam.tasks.task06

object ConsoleAdd extends App{
  def ReadLine: IO[String] = IO { scala.io.StdIn.readLine() }
  def PrintLine(msg: String): IO[Unit] = IO { println(msg) }

}