package week09.lectures

// Program number 2: Parametrized Constructor (Primary constructor)

class DemoClass02 (val a: Int, val b: Double, val c: String){
  val x = a   // var (can change the value) and val (can not change the value)
  var y = b   // retrieve(GET) and change(SET) the content of y because it is a var >>>> INTERNALLY SCALA CREATES 2 METHODS - GETTER AND SETTER
  val z = c   // ONLY retrieve(GET) the content of z because it is a val  >>>> INTERNALLY SCALA CREATES ONLY 1 METHOD - GETTER

  def addNumber() = x + y

 // println(s"x = ${x} and y = ${y} and z = ${z}")    You can use both of them because they'r doing same thing.
 // println("x = " + x + " and y = " + y + " and z = " + z)

}

object Constructor02 {

  def main(args: Array[String]): Unit = {
    println()

    val demoObject1 = new DemoClass02(5, 7.2, "Erdem") // Creating a object - Instance of class - Constructor: Will execute every thing in class
    val demoObject2 = new DemoClass02(6, 8.3, "Yusuf")

    // demoObject1.x = 3        // Error! Can not change(only retrieve) the content of x as it was defined as 'val' in the class and hence it only has Getter method
    // demoObject1.y = 7.2222   // OK! Can retrieve and change the content of y as it was defined as 'var' in the class and hence it has Getter and Setter method

    println(s"demoObject1 = ${demoObject1.x} ${demoObject1.y} ${demoObject1.z}")
    var result = demoObject1.addNumber()
    println(s"result = ${result}")    // 12.2

    println()

    println(s"demoObject1 = ${demoObject2.x} ${demoObject2.y} ${demoObject2.z}")
    result = demoObject2.addNumber()
    println(s"result = ${result}")    // 14.3


  }

}