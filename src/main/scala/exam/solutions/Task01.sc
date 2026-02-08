import scala.annotation.tailrec


// =====================================================================
//                            TASK 1 - v1
// =====================================================================
def isPolynom(x: Int): Boolean = {
  @tailrec
  def helper(x: Int, i: Int): Boolean = {
    if (x == (i * i * i) + i) true
    else if (x < (i * i * i) + i) false
    else helper(x, i + 1)
  }
  if (x < 0) helper(-x, 0) else helper(x, 0)
}

isPolynom(0)  == true
isPolynom(1)  == false
isPolynom(2)  == true
isPolynom(10)  == true
isPolynom(16) == false
isPolynom(1000100) == true
isPolynom(-2) == true
isPolynom(-10) == true
isPolynom(-16) == false


// =====================================================================
//                            TASK 1 - v2
// =====================================================================
def isPolynom(n: Int): Boolean = {
  @tailrec
  def loop(n: Int, i: Int): Boolean = n match {
    case n if i * i * i + i == n => true
    case n if (i * i * i + i > n) => false
    case _ => loop(n, i + 1)
  }

  if (n < 0) loop(-n, 0)
  else loop(n, 0)
}

isPolynom(0) == true
isPolynom(1) == false
isPolynom(2) == true
isPolynom(10) == true
isPolynom(16) == false
isPolynom(1000100) == true
isPolynom(-2) == true
isPolynom(-10) == true
isPolynom(-16) == false
  