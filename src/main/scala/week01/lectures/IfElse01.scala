package week01.lectures

object IfElse01 {

  def main(args: Array[String]): Unit = {
    println()

    val x = 5
    // println(a(x)) pattern matching

    if(x > 5)
      println("x is greater than 5")
    else if (x == 5)
      println("x is equal to 5")
    else
      println("x is less than 5")
  }

  /*
  def a(x: Int): String = x match {
    case 1 => "One"
    case 2 => "Two"
    case _ => "Greater than 1 and 2"
  }
  */
}



