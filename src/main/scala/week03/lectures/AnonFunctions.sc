
// So this is basically the still object oriented way of defining an anonymous function and
// instantiating it on the spot

// OOP way of defining anonymous func
/*
val doubler: Function1[Int, Int] = new Function1[Int, Int] {
  override def apply(x: Int): Int = {
    x * 2
  }
}
*/

// or

/*
val doubler: (Int => Int) = new (Int => Int) {
  override def apply(x: Int): Int = {
    x * 2
  }
}
*/

// Now in scala the way that we do that is just say
val doubler = (x: Int) => x * 2

// So what this does, it instantiates a new function one with the override def apply, which takes an
// x, which is an int and returns x *(times, multiply) 2
// This is syntactic sugar for all that crap and it's called an anonymous function or LAMBDA.

// syntax rules

// 1-)
// So this lambda thing ((x: Int) => x * 2) is a value, which is basically an instance of function1
// Now, what is a type of doubler ---> Int => Int

val doubler2: (Int => Int) = (x: Int) => x * 2

// Now given the fact I've declared doubler to be an Int => Int, I can actually remove this type(x: Int)

val doubler3: (Int => Int) = x => x * 2 // and let it be matched by the compiler just for a short hand of notation


// 2-) multiple params in a LAMBDA

val adder: (Int, Int) => Int = (a: Int, b: Int) => a + b
// or
val adder2: (Int, Int) => Int = (a, b) => a + b

// 3-) no params

val justDoSomething: (() => Int) = () => 3

// attention! be very careful
justDoSomething // Lambda/0x000001c581d38f90@4265947 // function itself
justDoSomething() // 3 // call

// 4-) curly braces with lambdas

val stringToInt = { (str: String) =>
  str.toInt
}

// 5-) MORE syntactic sugar

val niceIncrementer: Int => Int = (x: Int) => x + 1
// or
val niceIncrementer2: Int => Int = x => x + 1
// But a shorter way to write this is
val niceIncrementer3: Int => Int = _ + 1 // this is equivalent to x => x + 1

// If, for example, I have a two parameter function,

val niceAdder: (Int, Int) => Int = (a: Int, b: Int) => a + b
// or
val niceAdder2: (Int, Int) => Int = (a, b) => a + b
// or we could just simple way
val niceAdder3: (Int, Int) => Int =  _ + _ // this is equivalent to (a, b) => a + b


// Exercises

// 1- replace all all FunctionX calls with lambdas
// 2- Rewrite the "special" adder as an anonymous function


// 2

// mySolutions

// OOP way
/*
val superAdder: Function1[Int, Function1[Int, Int]] = new Function1[Int, Function1[Int, Int]] {
  override def apply(a: Int): Function1[Int, Int] = new Function1[Int, Int] {
    override def apply(b: Int): Int = {
      a + b
    }
  }
}
*/

// 2.1
/*
val superAdder: (Int => (Int => Int)) = new (Int => (Int => Int)) {
  override def apply(a: Int): Int => Int = new (Int => Int) {
    override def apply(b: Int): Int = {
      a + b
    }
  }
}
*/

val superAdder: (Int => (Int => Int)) = (x: Int) => (y: Int) => x + y
// or
val superAdder2 = (x: Int) => (y: Int) => x + y
// or
val superAdder3: (Int => (Int => Int)) = x => y => x + y


superAdder(3)(4)  // 7
superAdder2(3)(4) // 7
superAdder3(3)(4) // 7















