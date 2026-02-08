val x = 1 + 2 // expressions
println(x)

// Math expressions
// + - * / % & | ^ << >> >>>

println(2 + 3 * 4)

// == != > >= < <=
println(1 == x) // true

// ! && ||
println(!(1 == x)) // false

var aVariable = 2
aVariable += 3  // also works with -= *= /=
println(aVariable)

// Instructions (DO) vs Expression (VALUE)
// Instructions are executed(think Java), Expressions are evaluated(Scala)
// So instructions means "do" something vs an expressions, which means give me the value of something

// IF expressions

val aCondition = true
val aConditionalValue = if(aCondition) 5 else 3 // if expression
println(aConditionalValue)
println(if(aCondition) 5 else 3)
println(1 + 3)

var i = 0
while(i < 10) {
  println(i)
  i += 1
}

// NEVER WRITE THIS AGAIN
// EVERYTHING IN SCALA is an EXPRESSION
// DO NOT USE while loops or others loops in your Scala code or I'LL HAUNT YOU!

val aWeirdValue = (aVariable = 3) // Unit == void
println(aWeirdValue)

// Code blocks

val aCodeBlock = {
  val y = 2
  val z = y + 1

  if (z > 2) "Hello" else "goodbye"
}
println(aCodeBlock)

// Questions
// 1. difference between "hello world" vs println("hello world")?
// Answer of first question -> "hello world" is a value of type string, a "hello world" is a string literal
// but println("hello world" is an expression which is a side effect and if you've paid attention to side effects, they are expressions returning unit.

// 2.

val someValue = { // true
  2 < 3
}

val someOtherValue = { // 42
  if(someValue) 239 else 986 // Editor is warning you!
  42
}
println(someOtherValue)




















