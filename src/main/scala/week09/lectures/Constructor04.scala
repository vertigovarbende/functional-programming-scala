package week09.lectures

// Program number 4: Auxiliary constructors

class DemoClass04 (val a: Int, val b: Double, val c: String){
  val x = a
  var y = b
  val z = c

  //println(s"Primary constructor says: x = ${x} and y = ${y} and z = ${z}")

  def addNumber() = x + y

  def this() = {
    this(99, 88.88, "Hello Scala!")
    println(s"I came into auxiliary constructor with 0 parameters: x = ${x} and y = ${y} and z = ${z}")
  }

  def this(a: Int) = {
    this(a, 88.88, "Hello Scala")
    println(s"I came into auxiliary constructor with 1 parameters: x = ${x} and y = ${y} and z = ${z}")
  }

  def this(a: Int, b: Double) = {
    this(a, b, "Hello Scala")
    println(s"I came into auxiliary constructor with 2 parameters: x = ${x} and y = ${y} and z = ${z}")
  }

  def this(c: String) = {
    this(6, 66.66, c)
    println(s"I came into auxiliary constructor with 1 parameter that was c: String -> x = ${x} y = ${y} z = ${z}")
  }

}

object Constructor04 {

  def main(args: Array[String]): Unit = {
    println()

    // Primary Constructor
    val demoObject1 = new DemoClass04(5, 7.2, "Erdem")
    println(s"Primary constructor says: x = ${demoObject1.x} and y = ${demoObject1.y} and z = ${demoObject1.z}\n")

    // Auxiliary Constructor
    val demoObject2 = new DemoClass04()
    val demoObject3 = new DemoClass04(7)
    val demoObject4 = new DemoClass04(4, 8.1)
    val demoObject5 = new DemoClass04("Hello Java")

  }
}