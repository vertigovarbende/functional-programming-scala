// DREAM:  use function as first class element
// problem:

// So for now, doubler, which is an instance of a function like class, can be called like a function
// Scala'da sınıfların bir nesnesini oluşturduğun gibi, fonksiyonlarında bir nesnesini oluşturabilme imkanın var

val doubler = new Function[Int, Int] {
  override def apply(element: Int): Int = {
    element * 10
  }
}

doubler(3) // 30
doubler(5) // 50


// Now, the interesting thin is that Scala supports these function types out of the box, and the function types

// Function types = Function1/uptoFunction22
// but for function with one parameter and one result, this is function1 with A AND B
// function types = Function1[A, B]

// So this is a function type which is by default supported in Scala
// So if, for example

val stringToIntConverter = new Function1[String, Int] {
  override def apply(aString: String): Int = {
    aString.toInt
  }
}

stringToIntConverter("3") + 4

// Now, by default, Scala supports these function types up to 22 parameters
// So, for example, if I have a function that takes two ints and returns and int will be a new function2 with int,int and int

//                        parameters - Result
val adder = new Function2[Int, Int, Int] {
  override def apply(a: Int, b: Int): Int = {
    a + b
  }
}

adder(3, 4)


// So if I say adder is a function like

val adder2: Function2[Int, Int, Int] = new Function2[Int, Int, Int] {
  override def apply(a: Int, b: Int): Int = {
    a + b
  }
}

// val adder2: Function2[Int, Int, Int] -> This is the correct type right?
// But a syntactic sugar for this type is like
// val adder2:((Int, Int) => Int)   first two are arguments/parameters and last one is the result
// This is a syntactic sugar for function2

val adder3: ((Int, Int) => Int) = new Function2[Int, Int, Int] {
  override def apply(a: Int, b: Int): Int = {
    a + b
  }
}

// So this is getting closer to functional programming.
// So we have
// Function types Function2[A, B, R] === ((A, B) => R)

// But the elephant in the room this lecture is the major takeaway which is and I am writing this in all Caps
// ALL SCALA FUNCTIONS ARE OBJECTS OR INSTANCES OF CLASSES DERIVING FROM FUNCTION1, FUNCTION2 .. FUNCTION22


// Exercises

// 1- a function which takes 2 string and concatenates them // use function types
// 2- hocanın önceki derslere yazdığı functionu trait şekilde değilde böyle yaz myTransformer and myPredicate
// 3- define a function which takes an int and returns another function which takes an int and returns and int
//    - What's the type of this function
//    - How to do it? i mean how to actually implement this special function?





// 1

// mySolution
val concanateStrings: ((String, String) => String) = new Function2[String, String, String] {
  override def apply(text1: String, text2: String): String = {
    text1 + " " + text2
  }
}

concanateStrings("Erdem", "Yusuf")

// teacherSolution

def concatenator: (String, String) => String = new Function2[String, String, String] {
  override def apply(a: String, b: String): String = {
    a + " " + b
  }
}


concatenator("Hello", "Scala")


// 2

// mySolution

// myPredicate (T => Boolean)

val myPredicate: (Int => Boolean) = new Function1[Int, Boolean] {
  override def apply(a: Int): Boolean = {
    if (a % 2 == 0) true else false
  }
}

myPredicate(2) // true
myPredicate(3) // false
myPredicate(5) // false
myPredicate(8) // true

// mySolution with another way i tought

val myPredicate2: (Int => Boolean) = new (Int => Boolean) {
  override def apply(a: Int): Boolean = {
    if (a % 2 == 0) true else false
  }
}

myPredicate2(2) // true
myPredicate2(3) // false
myPredicate2(5) // false
myPredicate2(8) // true



// 3

// myTry

val myBigFunc: (Int => (Int => Int)) = new Function1[Int, (Int => Int)] {
  override def apply(a: Int): (Int => Int) = new Function1[Int, Int] {
    override def apply(b: Int): Int = {
      a * b
    }
  }
}

val edaFunc = myBigFunc(3)
edaFunc(4) // 12


// teacherSolution
// Function1[Int, Function1[Int, Int]]

val superAdder: Function1[Int, Function1[Int, Int]] = new Function1[Int, Function1[Int, Int]] {
  override def apply(x: Int): Function1[Int, Int] = new Function[Int, Int] {
    override def apply(y: Int): Int = {
      x + y
    }
  }
}

val adder4 = superAdder(3)

adder4(4)
superAdder(3)(4) // special function that curried function
