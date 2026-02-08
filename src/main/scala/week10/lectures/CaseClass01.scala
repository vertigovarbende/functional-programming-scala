package week10.lectures

case class Car(name: String, model: String) {
    val carName = name
    val carModel = model

    def printDetails() = println(s"Car name is ${carName} and Car model is ${carModel}")
    def printDetails1() = println(s"Car name is ${carName} or ${name} and Car model is ${carModel}")
}

object CaseClass01 {

  def main(args: Array[String]): Unit = {
    println("\n1-)\n")

    // 1-)
    val bmw = Car("BMW", "550")   // 1. No need to write 'new', since "apply" method is auto generated in case class
    bmw.printDetails()

    println("\n2-)\n")
    // 2-)
    // bmw.carName = "B.M.W" // if you define carName as an 'var' it will work
    // bmw.name = "B.M.W"  // 2. Constructor parameters is 'val' by default. Therefore mutator method is not generated and hence you can not change the name. However, if you change the constructor parameter to 'var', mutator method will be auto generated and you will be able to modify the value in variable
    //bmw.printDetails()

    // 2.1-)  ***
    /*  change the name value 'val' to 'var first
    println("\n\n")
    bmw.name = "Mercedes"
    bmw.printDetails()
    bmw.printDetails1()
    */


    // 3-)
    println("\n3-)\n")

    bmw match {case Car(a, b) => println("a:" + a + " b:" + b)}   // 3. Case class auto generate unapply method, used for patern matching


    // 4-) Autogenerates copy method

    println("\n4-)\n")

    val mercedes = bmw.copy("Mercedes")
    mercedes.printDetails()
    bmw.printDetails()

    // 5-) equals and hascode method

    println("\n5-)\n")

    println(bmw == mercedes) // false!

    // 6-) toString method is auto implemented

    println("\n6-)\n")

    println(bmw)

  }

}
