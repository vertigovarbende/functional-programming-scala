val myFirstOption: Option[Int] = Some(4)
val noOption: Option[Int] = None

myFirstOption

// unsafe APIs

def unsafeMethod(): String = null
// val result = Some(null) // wrong

val result = Option(unsafeMethod()) // Some or None


// So the whole point of OPTIONS is that we should never do null checks ourselves






