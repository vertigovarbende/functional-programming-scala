package week12.exercises.task5

import week12.exercises.task1.IO

trait Monad[M[_]] {
  def lift[A](a: => A): M[A]
  def flatMap[A, B](ma: M[A])(f: A => M[B]): M[B]
  def map[A, B](ma: M[A])(f: A => B): M[B] = flatMap(ma)(a => lift[B](f(a)))
}

case class StateT[M[_], S, A](run: S => M[(A, S)]) {
  def flatMap[B](g: A => StateT[M, S, B])(implicit M: Monad[M]): StateT[M, S, B] = StateT { (s0: S) =>
    M.flatMap(run(s0)) {
      case (a, s1) => g(a).run(s1)
    }
  }
  def map[B](f: A => B)(implicit M: Monad[M]): StateT[M, S, B] = flatMap(a => StateT.point(f(a)))
}

object StateT {
  def point[M[_], S, A](v: A)(implicit M: Monad[M]): StateT[M, S, A] = StateT(run = s => M.lift((v, s)))
}

object CandyDispenser extends App{
  def getLine(): IO[String] = IO(scala.io.StdIn.readLine())
  def putStr(s: String): IO[Unit] = IO(print(s))

  implicit val IOMonad: Monad[IO] = new Monad[IO] {
    def lift[A](a: => A): IO[A] = IO(a)

    def flatMap[A, B](ma: IO[A])(f: A => IO[B]): IO[B] = ma.flatMap(f)
  }

  case class Machine(locked: Boolean, candies: Int, coins: Int)


}