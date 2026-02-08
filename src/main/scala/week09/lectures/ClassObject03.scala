package week09.lectures

// Program2: Singleton

object DemoObjectB { // 1st Note: Instead of class, this is object
  val x = 2
  val y = 5.5

  def addValue() = x + y

  println(s"x = ${x}, y = ${y}")

}

object SingletonDemoA {

  def main(args: Array[String]): Unit = {
    println("\n")

    // val demoObjectB1 = new DemoObjectB   Error! 2nd Note: if you uncomment it, it will give error, as can not create object from an object
    println(DemoObjectB.x + " " + DemoObjectB.y) // 3rd Note: Access variable as objectName.variableName

    val a = DemoObjectB.addValue()   // 4th Note: Access method/function as objectName.methodName
    println(a)

  }

}