package week01.lectures

object Strings02 {

  def main(args: Array[String]): Unit = {
    println("\nString Methods\n")

    var greetings = "Hello World!"    // Data type String is not defined. Auto interpreted
    println(greetings)
    var greetingsNew: String = "Hello Turkey!"  // Data type String is defined
    println(greetingsNew)

    // 1-) Method to get length of String (Accessor Method - Any method (Eg: length()) used to get information of an object (Eg: greetings) is called Accessor Methods)
    // return type --> int
    println("\n1-)\n")

    var lengthOfString = greetings.length
    println("Length of String greetings : Hello World! is " + lengthOfString)

    // 2-) Concat method
    println("\n2-)\n")

    var var1 = "Hello "
    var var2 = "World"
    println(var1 + var2)    // You can concat using '+' operator/method
    // or
    println(var1.concat(var2))  // You can also use concat method

    println((var1 + var2 + "!").length) // 12
    // or
    var var3 = var1 + var2 + "!"
    println(var3.length)

    // 3-) To get character at given index  // return type --> char
    println("\n3-)\n")

    println(var3.charAt(6))

    // 4-) Equals method  // return type --> boolean
    println("\n4-)\n")

    // Gives true, if both the Strings are having same contents
    var varA = "Hello World!"
    var varB = "Hello World!"
    println(varA.equals(varB))    // true

    // Gives false, if both the Strings are having different contents
    var varC = "Hello Turkey!"
    println(varA.equals(varC))    // false

    // You can also do it this way
    println(varA == varB)         // true
    println(varA == varC)         // false

    // 5-) isEmpty
    println("\n5-)\n")

    println("varC isEmpty? " + varC.isEmpty)


    // String Formatting
    println("\nString Formatting\n")

    var nameOfCar = "Mercedes"
    var costOfCar = 500_000
    var milageOfCar = 8.5

    printf("Name of Car is %s and cost of Car is %d and milage of Car is %.1f\n", nameOfCar, costOfCar, milageOfCar)

    // Multi Line Strings
    // Note: Use 3 double inverted commas """ string """. Also use '|' symbol and stripMargin function for orientation
    println("\nMulti Line Strings\n")

    var multiLineString =
      """Hello
        |World
        |How
        |are
        |you
      """.stripMargin
    println(multiLineString)

    var multiLineStringA =
      """Hello
        World
        How
        are
        you
      """.stripMargin
    println(multiLineStringA)

    var multiLineStringB =
      """Hello
        $World
        $How
        $are
        $you
      """.stripMargin('$')
    println(multiLineStringB)

    // String Interpolation
    println("\nString Interpolation\n")

    // 1-) 's' String Interpolator
    println("1-) 's' String Interpolator\n")
    var name = "Erdem"
    println("Hello " + name + ", How are you?") // using '+' to concat
    println(s"Hello $name, How are you?") // using 's' interpolator. Widely used

    // 2-) 'f' Interpolator
    println("\n2-) 'f' Interpolator\n")

    name = "PM Erdem"
    var salary = 20000.2
    println(f"Name is $name%s and salary is $salary%.1f and designation is PM")

    // 3-) raw Interpolator - Same as 's' interpolator but does not perform escaping, escaping - \n \t
    println("\n3-) raw Interpolator\n")

    println(s"Hello World!\nHow are you?")
    println(raw"Hello World!\nHow are you?")


    //** Read through all methods of string in java - https://www.javatpoint.com/java-string
    //** Practice from - https://data-flair.training/blogs/scala-string-method/

  }

}
