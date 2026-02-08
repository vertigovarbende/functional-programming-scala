package week06.lectures

object Arrays02 {

  def main(args: Array[String]): Unit = {
    println()
    val marks = Array(58, 36, 98, 18, 56, 45, 95, 37, 76, 82, 19, 2, 100)

    // To print all the elements of an array using option 1: for loop and option 2: foreach

    // Option no 1: using for loop
    for(mark <- marks)
      println(mark)

    println()

    // Option no 2: using foreach
    marks.foreach(println)

    println()

    // Find the average marks using option 2: using foreach loop
    var totalMarks = 0
    marks.foreach(mark => totalMarks += mark)
    var averageMarks = totalMarks / marks.length
    println(s"Total Marks is ${totalMarks} and Average Marks is ${averageMarks}")

    // another way using foreach loop
    totalMarks = 0
    averageMarks = 0
    marks.foreach(totalMarks += _)
    averageMarks = totalMarks / marks.length
    println(s"Total Marks is ${totalMarks} and Average Marks is ${averageMarks}")

    // foreach, you can get multiple outputs, example: marks.foreach(println) will give you multiple output
    // foreach, you can also get one final output, example: marks.foreach(mark => totalMarks += mark) will give you totalMarks

    println()

    // map --> You will always get multiple output

    var newMarks = marks.map(mark => mark + 10)
    newMarks.foreach(println)

    println()

    // another way using map

    var newMarks2 = marks.map(_ + 10)
    newMarks2.foreach(println)

    // If you want to do same operation on each element of an Array ---> Use map (Note: You can also do with foreach/for loop but it will be slow)
    // If you want to take Sum/get single output (eg: total marks), use foreach
    
  }

}
