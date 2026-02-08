package week09.lectures

object OOPBasics extends App{

  println()
  val person = new Person("John", 26)
  println(person.age)
  println(person.x)
  person.greet("Daniel")
  person.greet()

  // exercises

  val author = new Writer("Charles", "Dickens", 1812)
  val imposter = new Writer("Charles", "Dickens", 1812)
  val novel = new Novel("Great Expectations", 1861, author)

  println(novel.authorAge())
  println(novel.isWrittenBy(author))
  println(novel.isWrittenBy(imposter))


}

class Person(name: String, val age: Int = 0) {
  val x = 2

  println( 1 + 3)

  // overloading
  def greet(name: String): Unit = println(s"${this.name} says: Hi, $name")
  def greet(): Unit = println(s"Hi, I am ${name}")

  // multiple constructors
  def this(name: String) = this(name, 0) // If you define default val for age you dont need this constructor
  def this() = this("John Doe")
}

// class parameters are NOT FIELDs
// Not, the way that you would convert a class parameter to a field would be to add the Val or var keyword

/*
   Novel and a Writer class

  Writer: first namei surname, year of birth
        - method fullname

  Novel: name, year of release, author
        - authorAge --> age of author
        - isWrittenBy(author)
        - copy (new year of release) = new instance of Novel
 */


class Writer(firstName: String, surname: String, val yearOfBirth: Int) {
  def fullName(): String = s"${firstName} ${surname}"
}

class Novel(name: String, yearOfRelease: Int, author: Writer) {
  def authorAge(): Int = yearOfRelease - author.yearOfBirth
  def isWrittenBy(author: Writer) = author == this.author
  def copy(newYear: Int): Novel = new Novel(name, newYear, author)
}

/*
  Counter class
  - receives an int value
  - method returns current count
  - method to increment/decrement counter by one => new Counter
  - overload inc/dec to receive an amount

 */


















