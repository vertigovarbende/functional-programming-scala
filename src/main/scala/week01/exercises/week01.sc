// Task 1
val x = 12
val c1 : Double = x * 9
val c2 : Double = c1 / 5
val c3 = c2 + 32
val d1: Int = x * 9
val d2: Int = d1 / 5
val d3: Int = d2 + 32

// Task 2
val x1 = 12
if (x1 > 10) 12 else 14
if (x1 > 10) 12 else 14L
if (x1 > 10) 12 else 14.0
if (x1 > 10) 12 else "14"

// Task 3
val d = {}


// Task 4
"crazy" * 3

// Task 5
"asdf".take(3)
"asdf".drop(2)
"asdf".takeRight(3)
"asdf".dropRight(3)

// Task 6
val s1 = "asdf"
val s2 = "qwer"
s1 < s2
s1 > s2

// Task 7
val s = "qwerty"
s + " " + s.reverse

// Task 8
val y1 = 4
y1 match {
  case 1  => "January"
  case 2  => "February"
  case 3  => "March"
  case 4  => "April"
  case 5  => "May"
  case 6  => "June"
  case 7  => "July"
  case 8  => "August"
  case 9  => "September"
  case 10 => "October"
  case 11 => "November"
  case 12 => "December"
}

val month = "April"
month match {
  case "January"   => 1
  case "February"  => 2
  case "March"     => 3
  case "April"     => 4
  case "May"       => 5
  case "June"      => 6
  case "July"      => 7
  case "August"    => 8
  case "September" => 9
  case "October"   => 10
  case "November"  => 11
  case "December"  => 12
}

val s3 = "Monday"
s3 match {
  case "Monday"    => 1
  case "MON"       => 1
  case "Tuesday"   => 2
  case "TUE"       => 2
  case "Wednesday" => 3
  case "WED"       => 3
  case "Thursday"  => 4
  case "THU"       => 4
  case "Friday"    => 5
  case "FRI"       => 5
  case "Saturday"  => 6
  case "SAT"       => 6
  case "Sunday"    => 7
  case "SUN"       => 7
}
