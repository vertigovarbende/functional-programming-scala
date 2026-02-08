def trFact(n: Int, acc: Int = 1): Int = {
  if (n <= 1) acc
  else trFact(n - 1, n * acc)
}

// Now, the idea here with the tail recursive factorial written in this fashion is that basically
// the only useful use case of the tail recursive factorial function that we wrote earlier is to start with
// the accumulator equals one
// So basically, if you want the factorial of then, you always call trFact with ten and one
val fact10 = trFact(10, 1)

// And in general, if you want the factorial of anything, you could call the the tail recursive factorial with that
// thing and one

// So basically the accumulator starts up with one every single time.


// So in some occasions we end up creating functions which will be called with same parameters 99% of the time,
// which is the case with our accumulator(trFact(acc: Int) right over here.

// So this is one of two things
// Either this accumulator pollutes the function signature because we're only interested in the end parameter
// We're only interested in factorial of N
// This is only a technicality that allows us to write the tail-recursive version

// So either the accumulator spoils our function signature or we need to wrap this up into a bigger function,
// which was the case of our previous implementation.

// Fortunately, Scala allows us to pass default values for some parameters that we don't really want to appear every single time,
// and the way that we do that is specifying a default value at the parameter level.
// def trFact(n: Int, acc: Int = 1):

// This basically says that if I don't pass the accumulator value, it's going to be implied as one.
// So I can simply say the factorial of ten is the tail-recursive factorial with parameter ten only and
// the accumulator will be implied the value one.

// val fact10 = trFact(10)

// Now that doesn't really stop me from passing in the accumulator if I do want to.
// So if I say pass it with some other parameter, say I want two times the factorial of ten, I can actually
// do that even though I have specified a default value for accumulator.

// val fact10 = trFact(10, 2)