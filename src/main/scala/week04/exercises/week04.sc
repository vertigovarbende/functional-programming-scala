import scala.annotation.tailrec

// =====================================================================
// TASK 1 - v1: count down from n to 0
// =====================================================================
def separate(n: Int): String = {
  @tailrec
  def loop (n: Int, acc: String): String = {
    if (n < 0) acc
    else loop(n - 1, s"$acc ${n.toString}")
  }
  if (n < 0) loop(-n, "").trim else loop(n, "").trim
}

separate(5) == "5 4 3 2 1 0"
separate(3) == "3 2 1 0"
separate(6) == "6 5 4 3 2 1 0"
separate(-6) == "6 5 4 3 2 1 0"
separate(-3) == "3 2 1 0"
separate(-5) == "5 4 3 2 1 0"


// =====================================================================
// TASK 1 - v2: count down from n to 0
// =====================================================================
def countDown(n: Int) = {
  @tailrec
  def loop (n: Int, acc: String): String = n match {
    case n if n < 0 => acc
    case _ => loop(n - 1, s"$acc$n ")
  }
  loop(n, "").trim
}
countDown(-1) == ""
countDown(0) == "0"
countDown(1) == "1 0"
countDown(5) == "5 4 3 2 1 0"



// =====================================================================
// TASK 2 - v1: check whether a string is a palindrome
// =====================================================================
def palindrome(aString: String): Boolean = {
  @tailrec
  def loop (aString: String, bString: String, acc: Int): Boolean = {
    if (aString == bString) true
    else if (aString.charAt(acc).toString != bString.charAt(aString.length - acc).toString) false
    else loop(aString.charAt(acc + 1).toString, bString.charAt(aString.length - (acc + 1)).toString, acc + 1)
  }
  loop(aString, aString, 0)
}

palindrome("") == true
palindrome("a") == true
palindrome("ab") == false
palindrome("aa") == true
palindrome("aba") == true
palindrome("abba") == true
palindrome("abca") == false


// =====================================================================
// TASK 2 - v2: check whether a string is a palindrome
// =====================================================================
@tailrec
def checkPalindrome(s: String): Boolean = s match {
  case "" => true
  case s if s.length == 1 => true
  case _ if s.head == s.last => checkPalindrome(s.substring(1, s.length - 1))
  case _ => false
}
checkPalindrome("") == true
checkPalindrome("a") == true
checkPalindrome("ab") == false
checkPalindrome("aa") == true
checkPalindrome("aba") == true
checkPalindrome("abba") == true
checkPalindrome("abca") == false


// =====================================================================
// TASK 3 - v1: sum the digits of a number
// =====================================================================
def sumDigit(n: Int): Int = {
  @tailrec
  def loop(n: Int, acc: Int): Int = n match {
    case 0 => acc
    case n if (n < 0) => loop(-n, acc)
    case _ => loop(n / 10, acc + n % 10)
  }
  loop(n, 0)
}

sumDigit(0) == 0
sumDigit(9) == 9
sumDigit(10) == 1
sumDigit(1024) == 7
sumDigit(-10) == 1


// =====================================================================
// TASK 3 - v2: sum the digits of a number
// =====================================================================
def sumOfDigits(n: Int) = {
  @tailrec
  def loop(n: Int, acc: Int): Int = n match {
    case 0 => acc
    case n if n < 0 => loop(-n, acc)
    case _ => loop(n / 10, acc + n % 10)
  }
  loop(n, 0)
}

sumOfDigits(0) == 0
sumOfDigits(9) == 9
sumOfDigits(10) == 1
sumOfDigits(12) == 3
sumOfDigits(1024) == 7
sumOfDigits(654321) == 21
sumOfDigits(-1) == 1
sumOfDigits(-15) == 6


// =====================================================================
// TASK 4 - v1: reverse digits of number 143 => 431
// =====================================================================
def reverseDigit(n: Int): String = {

  def loop(n: Int, acc: Int): String = n match {
    case n if n < 10 => (acc * 10 + n).toString
    case n if (n < 0) => "-" + loop(-n, acc)
    case _ => loop(n / 10, acc * 10 + (n % 10))
  }

  n match {
    case 0 => "0"
    case n => loop(n, 0)
  }
}

reverseDigit(0) == "0"
reverseDigit(1) == "1"
reverseDigit(9) == "9"
reverseDigit(10) == "01" // ???
reverseDigit(341) == "143"
reverseDigit(-341) == "-143" // ???

// =====================================================================
// TASK 4 - v2: reverse digits of number 143 => 431
// =====================================================================
def reverseDigits(n: Int) = {
  @tailrec
  def loop(n: Int, acc: String): String = n match {
    case n if n < 10 => acc + n
    case _ => loop(n / 10, acc + n % 10)
  }
  n match {
    case 0 => "0"
    case n if n < 0 => s"-${loop(-n, "")}"
    case _ => loop(n, "")
  }
}
reverseDigits(0) == "0"
reverseDigits(1) == "1"
reverseDigits(9) == "9"
reverseDigits(10) == "01"
reverseDigits(341) == "143"
reverseDigits(-341) == "-143"



// =====================================================================
// TASK 5 - v1: count a char in a string
// =====================================================================
def howMany(aString: String, aChar: Char): Int = {
  @tailrec
  def loop(aString: String, aChar: Char, acc: Int, i: Int): Int = aString match {
    case "" => acc
    case n if (aString.length == i) => acc
    case n if (aChar != aString.charAt(i)) => loop(aString, aChar, acc, i + 1)
    case _ => loop(aString, aChar, acc + 1, i + 1)
  }
  loop(aString.toUpperCase, aChar.toUpper, 0, 0)
}

howMany("", 'a') == 0
howMany("abaacd", 'a') == 3
howMany("Erdem", 'e') == 2
howMany("AbAacd", 'a') == 3


// =====================================================================
// TASK 5 - v2: count a char in a string
// =====================================================================
def howMany2(aString: String, aChar: Char): Int = {
  @tailrec
  def loop(aString: String, aChar: Char, acc: Int): Int = aString match {
    case "" => acc
    case aString if (aString.charAt(0) == aChar) => loop(aString.substring(1), aChar, acc + 1)
    case _ => loop(aString.substring(1), aChar, acc)
  }
  loop(aString, aChar, 0)
}

howMany2("", 'a') == 0
howMany2("a", 'a') == 1
howMany2("a", 'b') == 0
howMany2("ababaa", 'a') == 4


// =====================================================================
// TASK 5 - v3: count a char in a string
// =====================================================================
def countChar(s: String, c: Char) = {
  @tailrec
  def loop(s: String, c: Char, acc: Int): Int = s match {
    case "" => acc
    case s if s.charAt(0) == c => loop(s.substring(1), c, acc + 1)
    case _ => loop(s.substring(1), c, acc)
  }
  loop(s, c, 0)
}
countChar("", 'a') == 0
countChar("a", 'a') == 1
countChar("a", 'b') == 0
countChar("ababaa", 'a') == 4



// =====================================================================
// TASK 6 - v1: convert decimal number to binary
// =====================================================================
def decimalToBinary(n: Int ) = {
  @tailrec
  def loop(n: Int, acc: String): String = n match {
    case 0 => acc
    case _  => loop(n / 2, "" + n % 2 + acc)
  }
  if (n == 0) "0"
  else if (n < 0) s"-${loop(-n, "")}"
  else loop(n, "")
}
decimalToBinary(0) == "0"
decimalToBinary(1) == "1"
decimalToBinary(2) == "10"
decimalToBinary(8) == "1000"
decimalToBinary(-1) == "-1"
decimalToBinary(-31) == "-11111"



// it is hard aq ???
// =====================================================================
// TASK 7 - v1: create string with all substrings of given length of s separated by space
// =====================================================================
def allSubstringsWithLength(s: String, n: Int) = {
  @tailrec
  def loop(s: String, n: Int, acc: String, index: Int): String = index match {
    case index if n <= 0 => ""
    case index if index + n > s.length => acc
    case _ => loop(s, n, s"$acc ${s.substring(index, index + n)}", index + 1)
  }
  loop(s, n, "", 0).trim
}

allSubstringsWithLength("",1) == ""
allSubstringsWithLength("a", 1) == "a"
allSubstringsWithLength("ab", 1) == "a b"
allSubstringsWithLength("ab", 2) == "ab"
allSubstringsWithLength("abcd", 2) == "ab bc cd"
allSubstringsWithLength("abcd", 3) == "abc bcd"
allSubstringsWithLength("abcd", 4) == "abcd"
allSubstringsWithLength("abcd", 0) == ""


// create string with all non empty substrings of s separated by space
def allSubstrings(s: String) = {
  @tailrec
  def loop(s: String, acc:String, i: Int): String = i match {
    case i if i > s.length => acc
    case _ => loop(s, s"$acc ${allSubstringsWithLength(s, i)}", i + 1)
  }
  loop(s, "", 1).trim
}

allSubstrings("") == ""
allSubstrings("a") == "a"
allSubstrings("ab") == "a b ab"
allSubstrings("abcd") == "a b c d ab bc cd abc bcd abcd"