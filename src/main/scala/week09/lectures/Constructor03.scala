package week09.lectures

// Program number 3: Default parameters in constructor (Primary Constructor)

class DemoClass03 (val a: Int = 99, val b: Double = 88.88, val c: String = "Hello Scala!"){
  val x = a
  var y = b
  val z = c

  def addNumber() = x + y

   println(s"x = ${x} and y = ${y} and z = ${z}")
}

object Constructor03 {

  def main(args: Array[String]): Unit = {
    println("demoObject1\n")

    val demoObject1 = new DemoClass03(5, 7.2, "Erdem")

    println(s"demoObject1 = ${demoObject1.x} ${demoObject1.y} ${demoObject1.z}")  // 5 7.2 Erdem
    var result1 = demoObject1.addNumber()
    println(s"result1 = ${result1}")    // 12.2

    println("\ndemoObject2\n")

    val demoObject2 = new DemoClass03()

    println(s"demoObject2 = ${demoObject2.x} ${demoObject2.y} ${demoObject2.z}") // 99 88.88 Hello Scala!
    var result2 = demoObject2.addNumber()
    println(s"result2 =  ${result2}")   // 187.88

    println("\ndemoObject3\n")

    val demoObject3 = new DemoClass03(25)

    println(s"demoObject3 = ${demoObject3.x} ${demoObject3.y} ${demoObject3.z}")  // 25 88.88 Hello Scala!
    var result3 = demoObject3.addNumber()
    println(s"result3 =  ${result3}")   // 113.88

    println("\ndemoObject4 & demoObject5 & demoObject6\n")

   // val demoObject4 = new DemoClass2("Hello") // Error! You need to pass parameter in correct sequence, for out of sequence see next example

    val demoObject5 = new DemoClass03(c = "Hello") // OK!
    println(s"demoObject5 = ${demoObject5.x} ${demoObject5.y} ${demoObject5.z}")
    val demoObject6 = new DemoClass03(c = "Hello!", a = 5, b = 6.6)
    println(s"demoObject6 = ${demoObject6.x} ${demoObject6.y} ${demoObject6.z}")


    // val demoObject7 = new DemoClass2( , , "Hello") // can not do

  }

}