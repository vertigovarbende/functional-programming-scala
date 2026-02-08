val list = List(1, 2, 3)
list
list.head // first element in the list
list.tail // other elements in the list

// map
list.map(_ + 1) // it will add 1 to all numbers in the list


// filter
list.filter(_ % 2 == 0) // it is just using for filtering stuff

// flatMap
// If i have a function that turns in an element into a list

val toPair = (x: Int) => List(x, x + 1)
list.flatMap(toPair)

// Exercises

// print all combinations between two lists

val numbers = List(1, 2, 3, 4)
val chars = List('a', 'b', 'c', 'd')
val colors = List("black", "white")
// List("a1", "a2" ... "d4")

// for-comprehensions

// yield list geriye dönüyor

val forCombinations = for {
  n <- numbers if n % 2 == 0
  c <- chars
  color <- colors
} yield s"$c$n-$color"

forCombinations

for {
  n <- numbers
}println(n)



















