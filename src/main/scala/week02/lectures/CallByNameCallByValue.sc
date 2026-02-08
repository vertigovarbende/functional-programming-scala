def calledByValue(x: Long): Unit = {
  println("by value: " + x)
  println("by value: " + x)
}

// Now, this little arrow here tells the compiler that the parameter will be called by name.
// This is a different evaluating parameters in functions

def calledByName(x: => Long): Unit = {
  println("by name: " + x)
  println("by name: " + x)
}

// So normally with two functions with the same implementation, this guy returns a value and it will be printed twice
calledByValue(System.nanoTime())
// and with a calledByName with the same implementation, with the same expression. This guy will return a different time because by the time this think runs, the time will have changed
// So a different value buy still printed twice
calledByName(System.nanoTime())


// So first value is identical with second value
// but the value is one thing, but the fourth value instead of being identical, it's different


// EXPLANATION

// First, we choose the parameter to be of type LONG because the time functions in Scala and on the JVM return LONG
// '=>' and this explains the two different values here in the second by name call

// So in the by value call, the exact value of this expression(System.nanoTime()) is computed before the function evaluates. The same value is used in the function definition
// This is probably the style of calling parameters that you've used in other languages

/*
def calledByValue(x: Long): Unit = {
  println("by value: " + 778999490320300L)  So this value is indeed printed twice
  println("by value: " + 778999490320300L)
}
 */


// By contrast, in the by name call, this expressions(System.nanoTime()) is passed literally as is.
// That is why it's called by name and the expressions is evaluated every time

/*
def calledByName(x: => Long): Unit = {
  println("by name: " + System.nanoTime()) But System.nanoTime() here is evaluated two times, two different times
  println("by name: " + System.nanoTime())
}
 */

// And that is why we see two different values here in the by name instance


def infinite(): Int = 1 + infinite()
def printFirst(x: Int, y: => Int) = println(x)

// printFirst(infinite(), 34)
printFirst(34, infinite())







