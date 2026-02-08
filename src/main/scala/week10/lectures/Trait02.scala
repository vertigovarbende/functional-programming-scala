package week10.lectures

trait FourWheelerB {
    def tyres() = {println("4 Tyres is present in Four Wheeler")}
}

trait CarB {     // keyword trait
  def engine() = {println("Engine is 1000cc in a Car")}  // body is present for engine() method
  def tyres() = {println("4 Tyres is present in a Car")}
  def break(): Unit    // body is not present for break method. It should be implemented in the class that is extending trait car
}

class MercedesB extends FourWheelerB with CarB{    // keyword is 'extend' and 'with'
  def break() = {println("Disk Breaks in Mercedes")}  // unimplemented break() method is implemented here

  override def tyres(): Unit = super.tyres() // !!!! // if same method "tyres()" is implemented in multiple traits, it will be executed from the trait on right side
}

class MercedesB2 extends CarB with FourWheelerB {
  def break() = {println("Disk Breaks in Mercedes")}

  override def tyres(): Unit = super.tyres() // if same method "tyres()" is implemented in multiple traits, it will be executed from the trait on right side
}

object Trait02 {

  def main(args: Array[String]): Unit = {
    println()

    val m1 = new MercedesB
    m1.break()
    m1.tyres()
    m1.engine()

    println("\nSee the difference between 2 classes\n")

    val m2 = new MercedesB2
    m2.break()
    m2.tyres()
    m2.engine()

  }

}