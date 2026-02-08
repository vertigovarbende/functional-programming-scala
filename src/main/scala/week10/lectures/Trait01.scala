package week10.lectures

trait Car {     // keyword trait
  def engine() = {println("Engine is 1000cc")}  // body is present for engine() method

  def break(): Unit    // body is not present for break method. It should be implemented in the class that is extending trait car
  def tyres(): Unit    // body is not present for tyres method. It should be implemented in the class that is extending trait car

}

class Mercedes extends Car {    // keyword is extend
  def break() = {println("Disk Breaks")}  // unimplemented break() method is implemented here
  def tyres() = {println("4 Tyres")}      // unimplemented tyres() method is implemented here
}


object Trait01 {

  def main(args: Array[String]): Unit = {
    println()

    val m1 = new Mercedes
    m1.break()
    m1.tyres()
    m1.engine()
  }

}
