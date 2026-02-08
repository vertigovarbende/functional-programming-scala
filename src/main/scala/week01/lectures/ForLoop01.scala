package week01.lectures

object ForLoop01 {

  def main(args: Array[String]): Unit = {

    // it will execute for i from 1 to 10
    for (i <- 1 to 10)
      println("value of i is " + i)

    println()

    // it will execute for i from 1 until 10 // from 1 to 9
    for (i <- 1 until 10)
      println("value of i is using until " + i)


    println()

    // Nested for loop

    for (i <- 1 to 3) {
      for (j <- 1 to 3)
        println(s"value of i is ${i} and value of j is ${j}")
    }

    println()
    //  Nested for loop - Scala

    for(i <- 1 to 3; j <- 1 to 3)
      println(s"value of i is ${i} and value of j is ${j}")
  }

}
