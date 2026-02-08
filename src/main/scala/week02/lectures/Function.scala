package week02.lectures

// To demonstrate functions in Scala

object Function {

  def main(args: Array[String]): Unit = {
    println("\nHello World!")

    var x = 10
    var y = 20
    var result = addWithReturn(x, y)
    println(result)

    println("Addition of 10 and 20 is : " + addWithReturn(x, y))
    println("Addition of 10 and 20 is (withoutreturn1) : " + addWithoutReturn1(x, y))
    println("Addition of 10 and 20 is (withoutreturn2) : " + addWithoutReturn2(x, y))
    println("Addition of 10 and 20 is (withoutreturntype1) : " + addWithoutReturnType1(x, y))
    println("Addition of 10 and 20 is (withoutreturntype2) : " + addWithoutReturnType2(x, y))



    println("\n\nAddition of 10 and 20 is (addD) : " + addD(x, y))
    println("\n\nAddition of 10 and 20 is (addDWithBrackets) : " + addDWithBrackets(x, y))
   // println("\n\nAddition of 10 and 20 is (addD3Statement) : " + addD3Statement(x, y))

  }

  def addWithReturn(x: Int, y: Int): Int = {
     return x + y   // it isn't mandatory to specify return keyword
  }

  def addWithoutReturn1(x: Int, y: Int): Int = {
    var z = x + y
    z
  }

  def addWithoutReturn2(x: Int, y: Int): Int = {
    x + y
  }

  def addWithoutReturnType1(x: Int, y: Int) = {
    var z = x + y
    z
  }

  def addWithoutReturnType2(x: Int, y: Int) = {
    x + y
  }

  def addD(x: Int, y: Int) = x + y

  def addDWithBrackets(x: Int, y: Int) = {x + y}

  // Last statement will be return!
  /*
  def addD3Statement(x: Int, y: Int) = {x + y; x; y;}
  */


  /*  ERROR!
  def addWithoutReturnTypeWithKeyword(x: Int, y: Int) = {
    return x + y
  }
  */

// Q1: If you specify return type, is mandatory to specify return keyword?
// ANSWER: No, correct answer. Refer to : addWithoutReturn1 & addWithoutReturn2

// Q2: If you specify return keyword, is mandatory to specify return type?
// ANSWER: Yes, correct answer. Refer to: addWithoutReturnTypeWithKeyword && addWithReturn

// Q3: Is it mandatory to define brackets if there is only one line or one statement/expression in our function?
// ANSWER: No, we don't have to define or specify brackets. Refer to: addD & addDWithBrackets
}
