package week10.lectures

implicit class StringFuncClass(s: String) {
  def firstChar() = s.substring(0, 1)
  def nthCar(n: Int) = s.substring(n, n+1)
}

implicit class addAndMultiply(a: Int) {
  def addAndMultiply(b: Int) = (a + b) * b
}

object ImplicitClassBeginning {

  def main(args: Array[String]): Unit = {
    val strr = "Hello World"
    println(strr.toUpperCase())

    println(strr.firstChar()) // H
    println(strr.nthCar(6)) // W

    var a = 4
    println(a.addAndMultiply(5)) // 45

  }
}
