package week06.lectures

object Arrays03 {

  def main(args: Array[String]): Unit = {
    println()

    // reduceLeft

    var marks = Array(21, 25, 39, 58, 79, 64, 52, 94, 34)
    var totalMarks = 0
    marks.foreach(mark => totalMarks += mark)
    var averageTest = totalMarks / marks.length

    // My solution
    // var avg = marks.reduceLeft((x, y) => x + y) / marks.length  // you can do this with another function called sumLeft

    var avg = marks.reduceLeft((x, y) => (x + y) / 2)

    var avg2 = marks.reduceLeft((x, y) => {
      println(s"value of x is ${x} and y is ${y} and average ${(x + y) / 2}")
      (x + y) / 2
    })

    println(avg2)   // wrong
    println(avg)    // wrong
    println(averageTest)

    println()

    var shortReduceLeft = marks.reduceLeft(_ / 2 + _ / 2) // we cannot use brackets
    println(shortReduceLeft)


  }

}
