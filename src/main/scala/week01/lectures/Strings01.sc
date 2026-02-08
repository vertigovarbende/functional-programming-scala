val str: String = "Hello, I am learning Scala"

println(str.charAt(2)) // It will return the char at that index
println(str.substring(7, 11)) // 7 included 11 excluded
println(str.split(" ").toList)
println(str.startsWith("Hello"))
println(str.replace(" ", "-"))
println(str.toLowerCase())
println(str.toUpperCase())
println(str.length)


val aNumberString = "45"
val aNumber = aNumberString.toInt

println('a' +: aNumberString :+ 'z')
println(str.reverse)
println(str.take(2))

// Scala-specific: String interpolators

// S-interpolators
val name = "Erdem"
val age = 23
val greeting = s"Hello, my name is $name and I am $age years old"
val anotherGreeting = s"Hello, my name is $name and I will be turning ${age + 1} years old"

// F-interpolators

val speed = 1.2f
val myth = f"$name%s can eat $speed%2.2f burgers per minute"