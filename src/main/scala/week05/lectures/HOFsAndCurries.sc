

// How do you read this function
val superFunction: (Int, (String, (Int => Boolean)) => Int) => (Int => Int) =  null

// myRead
// func1(int,func2(string,func3(Int)) => func4(Int => Int)
// func1 result is func4 which is taking int as parameter and return int value
// func2 is taking 2 parameters that first one is String and second one is func3 which has parameter as an int

// teacherRead
// The return type is at the right hand side of this arrow here => (Int => Int)
// So the return type of this superFunction is another function which takes an int and returns and int

// Now the parameters here (Int, (String, (Int => Boolean)) => Int)
// one is an Int and the second is this whole guy over here (String, (Int => Boolean)) => Int
// and this guy is another function which takes an String

// ----------------------------
// Functional Programming = working with functions
// So we need to pass functions as parameters or return functions

// Higher Order Functions(HOFs) -> pass functions as parameters or return functions

// Now as we touched upon in the last videos, such a function that either
// takes function AS PARAMETERS or RETURN FUNCTION AS A RESULT is called a HIGH ORDER FUNCTIONS or affectionately a HOFs

// function that applies a function n times over a value x
// nTimes(f, n, x)
// nTimes(f, 3, x) = f(f(f(x))) = nTimes(f, 2, f(x)) = f(f(f(x)))
// nTimes(f, n, x) = f(f(...(x))) = nTimes(f, n - 1, f(x))

// Mine
// nTimes(f, 3, 5) -> nTimes(f, 2, f(5)) -> nTimes(f, 1, f(f(5)) -> nTimes(f, 0, f(f(f(5)))) -> f(f(f(5)))

def nTimes(f: Int => Int, n: Int, x: Int): Int = {
  if (n <= 0) x
  else nTimes(f, n - 1, f(x))
}

val plusOne = (x: Int) => x + 1 // val plusOne: (Int => Int) = (x: Int) => x + 1 --> val plusOne: (Int => Int) = x => x + 1
nTimes(plusOne, 10, 1)

// nTimesBetter(f, n) = x => f(f(f...(x)))
// increment10 = nTimesBetter(plusOne, 10) = x => plusOne(plusOne...(x))
// val y = increment10(1)

def nTimesBetter(f: Int => Int, n: Int): (Int => Int) = {
  if (n <= 0) (x: Int) => x
  else (x: Int) => nTimesBetter(f, n - 1)(f(x))
}

val plus10 = nTimesBetter(plusOne, 10)
plus10(1)




// Curried Functions

val superAdder: (Int => (Int => Int)) = (x: Int) => (y: Int) => x + y // val superAdder: (Int => (Int => Int)) = x => y => x + y
val add3 = superAdder(3)    // y => 3 + y
add3(10)
superAdder(3)(10)

// Functions with multiple parameter lists => curried function
def curriedFormatter(c: String)(x: Double): String = {
  c.format(x)
}

val standardFormat: (Double => String) = curriedFormatter("%4.2f")
val preciseFormat: (Double => String) = curriedFormatter("%10.8f")

standardFormat(Math.PI)
preciseFormat(Math.PI)










































