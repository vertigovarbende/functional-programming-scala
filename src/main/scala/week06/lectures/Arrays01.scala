package week06.lectures

object Arrays01 {

  def main(args: Array[String]): Unit = {
    println()

    val marks = Array(58, 36, 98, 18, 56, 45, 95, 37, 76, 82, 19, 2, 100)

    for(mark <- marks)  // Accessing each elements of an array marks
      println(mark)

    /*
    println("\nor my solution\n")

    for (i <- 0 until marks.length)
      println(marks(i))
    */

    /*
    println("\nor Another solution\n")

    for(i <- 0 to (marks.length - 1))
      println(marks(i))
    */

    println()
    // Average marks


    var totalMarks = 0
    var averageMarks = 0

    for (mark <- marks)
      totalMarks += mark

    averageMarks = totalMarks / marks.length
    println(s"Total Marks is ${totalMarks} and Average Marks is ${averageMarks}")

    /*
    for (i <- 0 to (marks.length - 1))
      totalMarks += marks(i)

    averageMarks = totalMarks / marks.length
    println(s"Total Marks is ${totalMarks} and Average Marks is ${averageMarks}")
    */


  }

}
