// Pattern Matching

// Example 1: Simple Pattern Matching
def matchPatternWithoutReturnType(x: Int) = x match {
   case 1 => "One"
   case 2 => "Two"
   case _ => "None of above"
}

def matchPatternWithReturnType(x: Int): String = x match {
   case 1 => "One"
   case 2 => "Two"
   case _ => "None of Above"
}

// withoutReturnType
matchPatternWithoutReturnType(1) // One
matchPatternWithoutReturnType(2) // Two
matchPatternWithoutReturnType(10) // None of above

// withReturnType

matchPatternWithReturnType(1)  // One
matchPatternWithReturnType(2)  // Two
matchPatternWithReturnType(10) // None of above



// Example 2: Any data type for input parameter and output parameter

def matchPattern(x: Any) = x match {
   case 1 => "One"
   case 2 => "Two"
   case "Three" => 3
   case "Four" => 4
   case _ => "None of above"
}

matchPattern(1)
matchPattern(2)
matchPattern("Three")
matchPattern("Four")

// or

println(matchPattern(1)) // One
println(matchPattern(2)) // Two
println(matchPattern("Three")) // 3
println(matchPattern("Four")) // 4
println(matchPattern(25)) // None of above



// Example 3: Using case class

case class Car(name: String, cost: Int)

val mercedes = new Car("Mercedes", 500_000)
val bmw = new Car("BMW", 700_000)
val jaguar = new Car("Jaguar", 1_000_000)
val mercedesA = new Car("MercedesA", 550_000)

for (car <- List(mercedes, bmw, jaguar, mercedesA)) {
   car match {
      case Car("Mercedes", 500_000) => println("Car is Mercedes, Congrats!")
      case Car("BMW", 700_000) => println("Car is BMW, Wow!")
      case Car("Jaguar", 1_000_000) => println("Car is Jaguar, OMG!")
      case Car(name, cost) => println("Car is " + name + " Cost is " + cost + " Thats Awesome!")
   }
}



// Example 4:


