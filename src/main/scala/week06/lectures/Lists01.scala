package week06.lectures

import scala.util.control.Breaks

object Lists01 {

  def main(args: Array[String]): Unit = {
    // List - similar to Arrays - It's a collection
    // List - List is immutable. i.e You can not change to contents of a List once is defined

    println()

    // For loop for Collection

    var numbersList = List(2, 4, 6, 8, 10, 12, 14, 16, 18, 20)
    for (i <- numbersList)
      println(s"value of i is ${i}")

    println()

    // For loop for Collection with filter

    var numberList2 = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    for (i <- numberList2) {
      if (i % 2 == 0)
        println(s"value of i is ${i} cift")
      else
        println(s"value of i is ${i} tek")
    }

    println()

    for (i <- numberList2 if i % 2 == 0)
      println(s"value of i is ${i}")

    println()

    for (i <- numberList2 if i % 2 == 0; if i != 4)
      println(s"value of i is ${i}")

    println()

    // For loop for Collection with filter & YIELD

    var numbersList3 = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    var evenNumbersList = for (i <- numbersList3 if i % 2 == 0) yield i
    println(evenNumbersList) // it will give even number list
    println(for (i <- numbersList3 if i % 2 != 0) yield i)

    println()

    // For loop for collections with filter & break statement
    // Important thing that break statement in scala is OO so If you want to use break statement in scala
    // firstly you have to create its object.
    // And also you have to import scala.util.control.Breaks library

    val breakObject = new Breaks
    var numbersList4 = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    breakObject.breakable {
      for (i <- numbersList4 if i % 2 == 0) {
        println(s"value of i is ${i}")
          if (i == 4) {
            println("I am breaking at 4")
            breakObject.break()
          }
      }
    }

  }
}
