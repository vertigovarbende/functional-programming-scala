import scala.annotation.tailrec

// =====================================================================
//                            TASK 1 - v1
// =====================================================================
def factorial(n: Int): Int = {
  @tailrec
  def fact(n: Int, acc: Int): Int = {
    if (n <= 1) acc
    else fact(n - 1, n * acc)
  }
  if (n < 0) -1 else fact(n, 1)
}

factorial(5) == 120
factorial(4) == 24
factorial(3) == 6
factorial(2) == 2
factorial(0) == 1
factorial(-1) == -1
factorial(-5) == -1

// =====================================================================
//                            TASK 1 - v2
// =====================================================================
def factorial(n: Int): Int = {
  @tailrec
  def loop(n: Int,  acc: Int): Int = n match {
    case n if n < 0 => -1
    case 0 => acc
    case _ => loop(n - 1, acc * n)
  }
  loop(n, 1)
}

factorial(-1) == -1
factorial(0) == 1
factorial(1) == 1
factorial(2) == 2
factorial(4) == 24



// =====================================================================
//                            TASK 2 - v1
// =====================================================================
// tail-recursive func
def isPrime(n: Int): Boolean = {
  @tailrec
  def helper(n: Int, i: Int): Boolean = {
    if (n == i) true
    else if (n % i == 0) false
    else helper(n, i + 1)
  }
  if (n < 0) helper(-n, 2) else helper(n, 2)
}

isPrime(2) == true
isPrime(3) == true
isPrime(5) == true
isPrime(6) == false
isPrime(8) == false
isPrime(11) == true
isPrime(-5) == true
isPrime(-13) == true

// =====================================================================
//                            TASK 2 - v2
// =====================================================================
def isPrime2(n: Int): Boolean = {
  @tailrec
  def helper(n: Int, i: Int): Boolean = n match {
    case n if(i == n) => true
    case n if (n % i == 0) => false
    case _ => helper(n, i + 1)
  }
  if (n < 0) helper(-n, 2)
  else if (n < 2) false
  else helper(n, 2)
}

isPrime2(1) == false
isPrime2(2) == true
isPrime2(3) == true
isPrime2(5) == true
isPrime2(6) == false
isPrime2(8) == false
isPrime2(11) == true
isPrime2(-5) == true
isPrime2(-13) == true

// =====================================================================
//                            TASK 2 - v3
// =====================================================================
def prime(n: Int): Boolean = {
  @tailrec
  def loop(n: Int, acc: Int): Boolean = n match {
    case n if n == acc => true
    case n if n % acc == 0 => false
    case _ => loop(n, acc + 1)
  }

  if (n < 2) false
  else if (n == 2) true
  else loop(n, 2)
}

prime(-2)
prime(1)
prime(2)
prime(3)
prime(4)
prime(5)
prime(6)
prime(13)
prime(63)
prime(32)
prime(31)




// =====================================================================
//                            TASK 3 - v1
// =====================================================================
def countsPrime(n: Int): Int = {
  @tailrec
  def isPrime(n: Int, i: Int): Boolean = {
    if (n == i) true
    else if (n % i == 0) false
    else isPrime(n, i + 1)
  }

  @tailrec
  def loop(n: Int, acc: Int): Int = {
    if (n <= 1) acc
    else if (isPrime(n, 2) == true) loop(n - 1, acc + 1)
    else loop(n - 1, acc)
  }
  if (n < 0) loop(-n, 0) else loop(n, 0)
}


countsPrime(1) == 0
countsPrime(2) == 1
countsPrime(3) == 2
countsPrime(4) == 2
countsPrime(5) == 3
countsPrime(7) == 4
countsPrime(16) == 6 // 2 3 5 7 11 13
countsPrime(40) == 12
countsPrime(-40) == 12
countsPrime(-5) == 3
countsPrime(-2) == 1

// =====================================================================
//                            TASK 3 - v2
// =====================================================================
def countPrimeNumbers(n: Int): Int = {
  @tailrec
  def loop(n: Int, acc: Int): Int = n match {
    case n if n <= 1 => acc
    case n if prime(n) => loop(n - 1, acc + 1)
    case _ => loop(n - 1, acc)
  }

  loop(n, 0)
}

countPrimeNumbers(1)
countPrimeNumbers(2)
countPrimeNumbers(3)
countPrimeNumbers(4)  
countPrimeNumbers(5)
countPrimeNumbers(7)
countPrimeNumbers(16)
countPrimeNumbers(40)




// =====================================================================
//                            TASK 4 - v1
// =====================================================================
// tail-recursive
def findSum(a: Int): (Int, Int) = {
  @tailrec
  def isPrime(n: Int, i: Int): Boolean = {
    if (n == i) true
    else if (n % i == 0) false
    else isPrime(n, i + 1)
  }
  @tailrec
  def loop(n: Int, x: Int): (Int, Int) = {
    if (isPrime(x, 2) && isPrime(n - x, 2)) (x, n - x)
    else loop(n, x + 1)
  }

  if (a < 4 || a % 2 != 0) (0, 0)
  else loop(a, 2)

}

findSum(8)


// =====================================================================
//                            TASK 4 - v2
// =====================================================================
def findPrimNumberDecomposition(n: Int): (Int, Int) = {
  @tailrec
  def loop(n: Int, acc: Int): (Int, Int) =
    if (prime(acc) && prime(n - acc)) (acc, n - acc)
    else loop(n, acc + 1)

  if (n < 4 || n % 2 != 0) (0, 0)
  else loop(n, 2)
}

findPrimNumberDecomposition(3)
findPrimNumberDecomposition(4)
findPrimNumberDecomposition(6)
findPrimNumberDecomposition(12)
findPrimNumberDecomposition(1024)
findPrimNumberDecomposition(1026)
findPrimNumberDecomposition(1028)
findPrimNumberDecomposition(1030)




// =====================================================================
//                            TASK 5 - v1
// =====================================================================
@tailrec
def gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

gcd(2, 2)
gcd(2, 3)
gcd(12, 9)
gcd(48, 36)
gcd(-2, 2)
gcd(3, -3)
gcd(-48, 36)



// =====================================================================
//                            TASK 6 - v1
// =====================================================================
@tailrec
def powerOfTwo(n: Int): Boolean = {
  if (n < 1) false
  else if (n == 1) true
  else if (n % 2 == 1) false
  else powerOfTwo(n / 2)
}

powerOfTwo(0) == false
powerOfTwo(1) == true
powerOfTwo(2) == true
powerOfTwo(3) == false
powerOfTwo(4) == true
powerOfTwo(12) == false
powerOfTwo(16) == true

// =====================================================================
//                            TASK 6 - v2
// =====================================================================
@tailrec
def powerOf2(n: Int): Boolean = n match {
  case n if n < 1 => false
  case n if n == 1 => true
  case n if n % 2 != 0 => false
  case _ => powerOf2(n / 2)
}

powerOf2(0)
powerOf2(1)
powerOf2(2)
powerOf2(3)
powerOf2(4)
powerOf2(12)
powerOf2(16)


// =====================================================================
//                            TASK 7 - v1
// =====================================================================
// toplamı veriyor bu aq
def divisors(n: Int): Int = {
  @tailrec
  def loop(n: Int, i: Int, acc: Int): Int = {
    if (i == n) acc + n
    else if (n % i == 0) loop(n, i + 1, i + acc)
    else loop(n, i + 1, acc)
  }
  if (n < 0) loop(-n, 1, 0) else if (n == 0) 0 else loop(n, 1, 0)
}

divisors(8) == 15 // 1 + 2 + 4 + 8
divisors(7) == 8
divisors(-7) == 8
divisors(6) ==  12 // 1 + 2 + 3 + 6
divisors(0) == 0 // 1 + 2 + 3 + 6


// asıl hali böyle sanırım. bir ara tekrardan bak buna
def countsDivisors(n: Int): Int = {
  @tailrec
  def loop(n: Int, i: Int, acc: Int): Int = {
    if (n == i) acc + 1
    else if (n % i == 0) loop(n, i + 1, acc + 1)
    else loop(n, i + 1, acc)
  }
  if (n < 0) loop(-n, 1, 0) else if (n == 0) 0 else loop(n, 1, 0)
}

countsDivisors(8) == 4 // 1 2 4 8
countsDivisors(2) == 2
countsDivisors(3) == 2
countsDivisors(4) == 3
countsDivisors(5) == 2
countsDivisors(6) == 4
countsDivisors(7) == 2
countsDivisors(13) == 2
countsDivisors(15) == 4
countsDivisors(-15) == 4
countsDivisors(-13) == 2
countsDivisors(0) == 0


// =====================================================================
//                     TASK 7 - v2 - teacherSolution galiba
// =====================================================================
def numberOfDivisors(n: Int): Int = {
  def isDivisor(n: Int, a: Int) = n % a == 0
  @tailrec
  def loop(n: Int, a: Int, acc: Int): Int =
    if (a == n) acc + 1
    else {
      val b = if (isDivisor(n, a)) acc + 1 else acc
      loop(n, a + 1, b)
    }

  loop(n, 1, 0)
}

numberOfDivisors(1)
numberOfDivisors(2)
numberOfDivisors(3)
numberOfDivisors(4)
numberOfDivisors(13)
numberOfDivisors(15)
numberOfDivisors(432)
numberOfDivisors(432 * 432 * 432)

// =====================================================================
//                            TASK 8 - v1
// =====================================================================
def findSmallestNumber(): Int = {
  @tailrec
  def loop(acc: Int): Int =
    if (!powerOf2(gcd(numberOfDivisors(acc), numberOfDivisors(acc * acc * acc)))) acc else loop(acc + 1)

  loop(1)
}
findSmallestNumber()
