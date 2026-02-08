val list = List(1, 2, 3)
val map = Map(1 -> "Tom", 2 -> "Max", 3 -> "John")

list.find(_ > 2).get // it will give first
map.get(1).get
map.get(2).get
map.get(3).get

val opt: Option[Int] = None
opt









