import scala.annotation.tailrec

// @tailrec // This one will give you an error
def factorial(n: Int): Int = {
  if (n <= 1) 1
  else {
    println("Computing factorial of " + n + " - I first need factorial of " +(n - 1))
    val result = n * factorial(n - 1)
    println("Computing factorial of " + n + " result " + result)
    result
  }
}

factorial(10)
// factorial(100000) StackOverflowError

// 1.ci kısım

// önce print -> 10 * fact(9)
// önce print -> 9 * fact(8)
// önce print -> 8 * fact(7)
// önce print -> 7 * fact(6)
// önce print -> 6 * fact(5)
// önce print -> 5 * fact(4)
// önce print -> 4 * fact(3)
// önce print -> 3 * fact(2)
// önce print -> 2 * fact(1)

// 2.ci kısım
//                                        1
// 10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * fact(1)
// result = 3_628_800

// 4500'den sonrasında StackOverflowError hatasi alacağız ancak bunun smart way'i var
// We will define an auxiliary function

/*
anotherFactorial(10) = factHelper(10, 1)
= factHelper(9, 10 * 1)
= factHelper(8, 9 * 10 * 1)
= factHelper(7, 8 * 9 * 10 * 1)
= factHelper(6, 7 * 8 * 9 * 10 * 1)
= ...
= factHelper(2, 3 * 4 * ... * 10 * 1)
= factHelper(1, 2 * 3 * 4 * ... * 10 * 1)
= if block will return "accumulator" = 2 * 3 * 4 * ... * 10 * 1

 */


def anotherFactorial(n: Int): Int = {
  def factHelper(x: Int, accumulator: Int): Int = {
    if (x <= 1) accumulator
    else factHelper(x - 1, x * accumulator)
  }
  factHelper(n, 1)
}

// Now, besides being a little fancier way of computing the factorial, the most interesting thing is
// that this way of writing the recursive function actually works with a big number

// We won't get StackOverflowError with this number but we are probably going to run out of integer representation
// So that's why we see zero here, because the number for 5000 is absolutely astronomical and it overflows the integer representation and at some point it will be zero

anotherFactorial(5000)

// The solution is

def anotherFactorial2(n: Int): BigInt = {
  @tailrec
  def factHelper(x: Int, accumulator: BigInt): BigInt = {
    if (x <= 1) accumulator
    else factHelper(x - 1, x * accumulator)
  }
  factHelper(n, 1)
}

anotherFactorial2(5000)

// So the question is why doesn't this guy crash with a StackOverflowError even though fact helper is also recursive
// The trick here is that we wrote factHelper right over here as the last expression(else factHelper(x - 1, x * accumulator) of its code path
// This allows Scala to preserve the same stack frame and not use additional stack frames for recursive calls
// In the previous implementation(factorial()), Scala needed a recursive call stack frame for each recursive call so
// that it computes the intermediate result so that it can then multiply it with a number and then pass it back from the stack

// But here(anotherFactorial2()) it doesn't need to. The Scala doesn't need to save intermediate results to be used later.
// So when you evaluate this recursive call, the current stack frame, for example factHelper of ten is replaced with factHelper of something else without using extra stack memory.
// This is called TAIL RECURSION and IntelliJ is smart enough to figure out that this method factHelper is TAIL RECURSIVE

// This guy (factorial()) is not TAIL RECURSIVE because the factorial recursive code does not occur as its last expression.
// So the key ingredient of TAIL RECURSION is to use a recursive call as the last expression on each code path that it occurs.

// If you're not sure if your function are TAIL RECURSIVE, you can add a tiny annotation before the function definiton
// You can add "@tailrec" and this guy will tell the compiler that this function is supposed to be tail recursive.
// If the function is not tail recursive, then the compiler will issue an error for you

// So if I add this annotation with the previous factorial function(factorial()), then the compiler will complain because it says recursive call not in tail position
// That is, it's not the last expression of it's code path

// FROM NOW ON We will try to make our recursive methods tail recursive because that's how we can actually achieve the iteration vs recursion approach that we talked about in the previous videos
// So the answer to the legitimate question of Daniel, how do I iterate when recursion is limited is a more complete
// WHEN YOU NEED LOOPS, USE _TAIL_RECURSION.


// isPrime -  tail-recursive - myTry

/*
def isPrime(n: Int): Boolean = {
  @tailrec
  def isPrimeHelper(x: Int, i: Int) : Boolean = n match {
    case n if (i == x) => true
    case n if (x % i == 0) => false
    case _ => isPrimeHelper(x, i + 1)
  }
  if(n < 0) isPrimeHelper(-n, 2) else isPrimeHelper(n, 2)
}

isPrime(5)
*/



// Exercises

// 1- Concatenate a string n times using tail-recursive

// mySolution
def concatenateString(aString : String, n: Int): String = {
  @tailrec
  def helper(x: String, n: Int): String = {
    if (n <= 1) x
    else helper(x.concat(aString), n - 1)
  }
  if (n < 0) helper(aString, -n) else helper(aString, n)
}

concatenateString("Erdem", 3)
concatenateString("Erdem", 4)
concatenateString("Erdem", 5)

// teacherSolution

@tailrec
def concatenateTailRec(aString: String, n: Int, accumulator: String): String = {
  if (n <= 0) accumulator
  else concatenateTailRec(aString, n - 1, aString + accumulator)
}

concatenateTailRec("Erdem", 3, "")
concatenateTailRec("Erdem", 4, "")
concatenateTailRec("Erdem", 5, "")


// 2- isPrime function tail-recursive

// mySolution
def isPrime(n: Int): Boolean = {
  @tailrec
  def isPrimeHelper(x: Int, i: Int) : Boolean = n match {
    case n if (i == x) => true
    case n if (x % i == 0) => false
    case _ => isPrimeHelper(x, i + 1)
  }
  if(n < 0) isPrimeHelper(-n, 2) else isPrimeHelper(n, 2)
}

isPrime(2)
isPrime(3)
isPrime(4)
isPrime(5)
isPrime(6)
isPrime(7)
isPrime(13)
isPrime(2423)
isPrime(9)

// teacherSolution

def isPrime2(n: Int): Boolean = {
  @tailrec
  def isPrimeTailrec(t: Int, isStillPrime: Boolean): Boolean = {
    if (!isStillPrime) false
    else if (t <= 1) true
    else isPrimeTailrec(t - 1, n % t != 0 && isStillPrime)
  }
  isPrimeTailrec(n / 2, true)
}

isPrime2(2003)  // true
isPrime2(629) // false




//3- Fibonacci numbers with tail-recursive

// teacherSolution

def fibonacci(n: Int): Int = {
  @tailrec
  def fiboTailrec(i: Int, last: Int, nextToLast: Int): Int = {
    if(i >= n) last
    else fiboTailrec(i + 1, last + nextToLast, last)
  }
  if (n <= 2) 1
  else fiboTailrec(2, 1, 1)
}

fibonacci(8) // 21