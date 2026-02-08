package week09.lectures

// Program number 1

class DemoClass01 {
  val x = 3
  val y = 2

  def addNumber() = x + y

  println(s"x = ${x} and y = ${y}")
  println("x = " + x + " and y = " + y)


}

object Constructor01 {

  def main(args: Array[String]): Unit = {
    println("\nHello World")

    val demoObject1 = new DemoClass01() // Creating a object - Instance of class - Constructor: Will execute every thing in class

  }

}
