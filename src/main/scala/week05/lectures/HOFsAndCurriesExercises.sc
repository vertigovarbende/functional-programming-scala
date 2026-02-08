// Examples

// 2- toCurry(f: (Int, Int) => Int) => (Int => Int => Int)
// fromCurry(f: (Int => Int => Int)) => (Int, Int) => Int

// 3- compose(f, g) => x => f(g(x))
// andThen(f, g) => x => g(f(x))


// task2
// teacherSolution

def toCurry(f: (Int, Int) => Int): (Int => (Int => Int)) = {
  x => y => f(x, y)
}

def fromCurry(f: (Int => (Int => Int))): (Int, Int) => Int = {
  (x, y) => f(x)(y)
}







