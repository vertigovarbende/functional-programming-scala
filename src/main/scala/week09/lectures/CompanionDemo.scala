package week09.lectures

class CompanionDemo {
  var x = 5

  def getValue() = println(s"Value of x is: ${x} and Value of Y is: ${CompanionDemo.y}")

}

object CompanionDemo {
  var y = 2.2

  def main(args: Array[String]): Unit = {
    println("\nHello World from Companion Demo")

    val objectForCompanionDemoClass = new CompanionDemo()
    println(s"Value of x when retrieved from companion object is ${objectForCompanionDemoClass.x}")
    println(s"Value of y when retrieved from companion object is ${y}\n\n")

    objectForCompanionDemoClass.getValue()

  }

}
