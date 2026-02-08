
def aFunction(a: String, b: Int): String = {
  a + " " + b
}

println(aFunction("Hello", 3))
// or
/*
def aFunction(a: String, b: Int) = a + " " + b
aFunction("Erdem", 23)
 */


// CAREFUL!
// In Scala 2 you can use function(if they have parentheses) with parentheses and without parentheses
// But in Scala 3 now forbids the mixup:
// Functions with parentheses must be called with parentheses
// Functions without parentheses must be called without parentheses!

def aParameterlessFunction(): Int = 42
println(aParameterlessFunction())
// println(aParameterlessFunction) // an error will be given error when you want to run it


// Recursive Function --> loop'a soktu amk

// Of course that is because we call the repeated function recursively and at some point a repeated function
// got into the 'n' equal one base case

def aRepeatedFunction(aString: String, n: Int): String = {
  if (n == 1) aString
  else aString + " " + aRepeatedFunction(aString, n - 1)
}
println(aRepeatedFunction("Hello", 3))

// In a normal programming language, you would use loops in Scala in a functional language, you use recursive functions!!
// SO WHEN YOU NEED LOOPS, USE RECURSION!! This is a fundamental idea of functional programming
// Even if you get this one idea right out of this course, you are already ahead of half of Scala programmers.


// hello + aRepeatedFunction("hello", 2)
// hello + hello + aRepeatedFunction("hello", 1)
// hello + hello + hello


// The compiler doesn't really complain If I delete the return type of a function and indeed if I hover over it, it says it still returns a string
// The compiler figures that out by looking at he implementation, which is the expression concatenating some strings

/*
def aFunction(a: String, b: Int) = {
  a + " " + b
}
*/

// BUT! If I delete the return type from A RECURSIVE FUNCTION, THE COMPİLER WILL COMPLAIN!
// That's because the compiler cannot figure out the return type of a recursive function on its own
/*
def aRepeatedFunction2(aString: String, n: Int) = {
  if (n == 1) aString
  else aString + " " + aRepeatedFunction2(aString, n - 1)
}
*/

// We normally need functions with side effects
// If we want something that has nothing to do with computation itself
// For example, printing something to the console, displaying something on screen, logging something
def aFunctionWithSideEffects(aString: String): Unit = println(aString)

// You can use the code blocks to define auxiliary things inside like values, variables and now auxiliary functions

// Arguman olarak girdiğin sayının bir eksiğiyle toplayıp geri döndüren fonksiyon

def aBigFunction(n: Int): Int =  {
  def aSmallerFunction(a: Int, b: Int): Int = a + b

  aSmallerFunction(n, n - 1)
}

aBigFunction(5)


// my question for myself
def calculateFrom1ToValue(n: Int): Int = {
  def calculatorLoop(a: Int): Int = n match {
    case n if a == 1 => 1
    case _ => a + calculatorLoop(a - 1)
  }
  if (n < 0) calculatorLoop(-n) else calculatorLoop(n)
}

calculateFrom1ToValue(5) // 15



// Exercises
// 1- A greeting function (name, age) => "Hi, my name is $name and I am $age years old
// mySolution
def greeting(name: String, age: Int): String = {
   s"Hi my name is ${name} and I am ${age} years old"
}

greeting("Erdem", 23)

// teacherSolution

def greetingForKids(name: String, age: Int): String = {
  s"Hi my name is ${name} and I am ${age} years old"
}



// 2- Factorial functions

// mySolutions
// 2.1

def factFunc(n: Int): Int = {
  if (n == 1) 1 else n * factFunc(n - 1)
}

factFunc(5) // 120
factFunc(4) // 24

// 2.2

def factFunc2(n: Int): Int = {
  def fact(a: Int): Int = {
    if (a == 1) 1 else a * fact(a - 1)
  }
  if(n < 0) fact(-n) else fact(n)
}

factFunc2(-5) // 120
factFunc2(-4) // 24

// 2.3 bence biraz gereksiz match expression

def factFunc3(n: Int): Int = {
  def fact(a: Int): Int = n match {
    case n if (a == 1) => 1
    case n if (a != 1) => a * fact(a -1)
  }
  if (n < 0) fact(-n) else fact(n)
}

factFunc3(-5) // 120
factFunc3(-4) // 24

// teacherSolution

def factorial(n: Int): Int = {
  if (n <= 0) 1 else n * factorial(n - 1)
}

factorial(5) // 120



// 3- A Fibonacci Function

// mySolution
def fibFunc(n: Int): Int = {
  def calFib(b: Int): Int = { // calculate the number
    if (b == 1) 1
    else if (b == 2) 1
    else calFib(b - 1) + calFib(b - 2)
  }
  if (n < 0) calFib(-n) else calFib(n)
}

fibFunc(7) // 13

// teacherSolution

def fibonacci(n: Int): Int = {
  if (n <= 2) 1
  else fibonacci(n - 1) + fibonacci(n - 2)
}

fibonacci(8) // 21




// 4- Tests if a number is prime

// mySolutions
// 4.1

def primeTest(n: Int): Boolean = {
  def loop(n: Int, i: Int): Boolean = {
    if (i == n) true
    else {
      if (n % i == 0) false
      else loop(n, i + 1)
    }
  }
  if (n < 0) loop(-n, 2) else loop(n, 2)
}

primeTest(2) // true
primeTest(3) // true
primeTest(4) // false
primeTest(5) // true
primeTest(6) // false
primeTest(7) // true
primeTest(8) // false
primeTest(9) // false
primeTest(10) // false
primeTest(11) // true

// 4.2

def primeTest2(n: Int): Boolean = {
  def loop(n: Int, i: Int): Boolean = n match {
    case n if i == n => true
    case n if n % i == 0 => false
    case _ => loop(n, i + 1)
  }
  if(n < 0) loop(-n, 2) else loop(n, 2)
}

primeTest2(2) // true
primeTest2(3) // true
primeTest2(4) // false
primeTest2(5) // true
primeTest2(6) // false
primeTest2(7) // true
primeTest2(8) // false
primeTest2(9) // false
primeTest2(10) // false
primeTest2(11) // true

// teacherSolution

def isPrime(n: Int): Boolean = {
  def isPrimeUntil(t: Int): Boolean = {
    if (t <= 1) true
    else (n % t != 0) && isPrimeUntil(t - 1)
  }
  isPrimeUntil(n / 2)
}

isPrime(37)
isPrime(2003)
isPrime(37 + 17)




