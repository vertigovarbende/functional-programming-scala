package week09.lectures

// Access modifiers in Scala
/**
 * public: can access anywhere (by default)
 * private: can access only in the class it is defined
 * protected: can access in class it is defined as well as in subclass extending the given class using Inheritance
 *
 * All variables and methods in a class are defined automatically public access in Scala (default public access)
 */

class Car {
  private var topClassExtraCost = 0 // private access
  protected var xyz = 10    // protected access
  var roadTax = 100         // public access

  // This is called Method!
  def cost(basicCost: Int) = basicCost + topClassExtraCost + roadTax

  def checkTax() = {
    roadTax = 10 // Unintentional. Done by mistake!
    roadTax
  }

  def printTax() = roadTax
}

class smallCar extends Car {
  println(xyz)  // we can use it because of protected access
  println(roadTax) // we can use use it because of public access
  //  println(topClassExtraCost) // we can't use it because of private access
}

object DemoClassObject {

  def main(args: Array[String]): Unit = {

    println("Hello abc")

    var bmw = new Car // this is an object of Car class
    println(bmw.roadTax)
    bmw.roadTax = 200
    println(bmw.roadTax)

    // object is an reference variable. It points the address of Class members
    var a = new Car
    println(a.roadTax.equals(40)) // false

    var resultBmw = bmw.cost(10_000)
    println(resultBmw)

    var mercedes = new Car
    var resultMercedes = mercedes.cost(10_000)
    println(resultMercedes)

    // Method with side effect
    println("roadTax is (with checkTax) : " + bmw.checkTax())
    println("roadTax is (with printTax) : " + bmw.printTax())

  }

  // These are called Functions!
  def printHello() = println("Hello!")
  // def printHello(): Unit = println("Hello!")

}
