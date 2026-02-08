import scala.annotation.tailrec

// =====================================================================
//                            TASK 3 - v1
// =====================================================================

def f1(a: List[String]): String = {
  @tailrec
  def loop(a: List[String], acc: String, i: Int): String = a match {
    case a if (i == a.length) => acc
    case a if a(i).equals("") => loop(a, acc, i + 1)
    case _ => loop(a, acc + a(i).last, i + 1)
  }
  loop(a, "", 0)
}

f1(List("ca", "db", "ec", "fd")) == "abcd"
f1(List("1a", "", "c", "3d")) == "acd"
f1(List("", "gggb", "hhc", "ddddd")) == "bcd"
f1(List("na", "mb", "gc", "")) == "abc"
f1(List("2a", "", "", "333d")) == "ad"
f1(List()) == ""

// =====================================================================
//                            TASK 3 - v2
// =====================================================================
def g(a: String, b: String) = b match {
  case "" => a
  case _ => b.charAt(b.length() - 1).toString() + a
}

def f(a: List[String]): String = a.foldLeft("")(g).reverse

f(List("ca", "db", "ec", "fd")) == "abcd"
f(List("1a", "", "c", "3d")) == "acd"
f(List("", "gggb", "hhc", "ddddd")) == "bcd"
f(List("na", "mb", "gc", "")) == "abc"
f(List("2a", "", "", "333d")) == "ad"
f(List()) == ""
