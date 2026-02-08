  def f(a: List[String]): String = ???

  f(List("ca","db","ec","fd")) == "abcd"
  f(List("1a","","c","3d")) == "acd"
  f(List("","gggb","hhc","ddddd")) == "bcd"
  f(List("na","mb","gc","")) == "abc"
  f(List("2a","","","333d")) == "ad"
  f(List()) == ""
