package week09.lectures

// Program 1: Revision

class DemoClassA(val a: Int, val b: Double) {
  val x = a
  val y = b

  def addValue() = x + y

  println(s"x = ${x}, y = ${y}")

}

object SingletonDemo {

  def main(args: Array[String]): Unit = {
    println("\n")

    var demoObjectA1 = new DemoClassA(5, 7.7)
    println(demoObjectA1.x + " " + demoObjectA1.y)

    var result = demoObjectA1.addValue()
    println(result)

    println

    demoObjectA1 = new DemoClassA(3, 2.2)
    println(demoObjectA1.x + " " + demoObjectA1.y)

    result = demoObjectA1.addValue()
    println(result)


  }

}
