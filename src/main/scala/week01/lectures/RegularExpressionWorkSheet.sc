import scala.util.matching.Regex

// Regular Expression

val stringToFind = "Hello How are you? Hello again"

// First Syntax
val pattern = new Regex("Hello")

(pattern findFirstIn(stringToFind)).mkString      
(pattern findAllIn(stringToFind)).mkString(", ")

// Second Syntax
val newPattern = "Hello".r

(pattern findFirstIn(stringToFind)).mkString
(pattern findAllIn(stringToFind)).mkString(", ")

