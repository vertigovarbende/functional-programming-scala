// Seq

val aSequence = Seq(1, 3, 2, 4)
aSequence
aSequence.reverse
aSequence.apply(2) // o indexteki elemeni gösterecek
aSequence(2)

aSequence ++ Seq(7, 5, 7) // ekleyecek

aSequence.sorted // sıralayacak

// Ranges
val aRange: Seq[Int] = 1 to 10
aRange.foreach(print)


// LIST

val aList = List(1, 2, 3)
val prepended = 42 :: aList // syntactic sugar to ad particular value to list

// you can also do like this to

val prependedAnother = 42 +: prepended :+ 53 // ne tarafına koyarsan sayıyı o tarafından ekliyor 53 -> sag 42 -> sol

val apples5 = List.fill(5)("apple") // fill is a curried function that takes in a number and a value and constructs a list with five times
aList.mkString("-|-") // it will put "-|-" between all numbers


// Arrays

val numbers = Array(1, 2, 3, 4)
val threeElements = Array.ofDim[String](3)
threeElements

// mutation
numbers(2) = 0 // syntax sugar for number.update(2, 0)
numbers // 1 2 0 4

// arrays and seq
val numbersSeq: Seq[Int] = numbers
numbersSeq



























