// Scala 3 交叉类型示例
@main
def main(): Unit =
  // 使用交叉类型
  val person: Person & Serializable = Person("Alice", 30)
  println(s"交叉类型: $person")

  // 交叉类型可以调用两个类型的方法
  def printInfo(p: Person & Printable): Unit =
    p.printName()
    p.printValue()

  val obj = Person("Bob", 25)
  printInfo(obj)

  // 泛型与交叉类型
  def process[T <: Person & Printable](t: T): Unit =
    t.printName()
    t.printValue()

  process(person)

// ==================== 类型定义 ====================

class Person(val name: String, val age: Int):
  override def toString: String = s"Person($name, $age)"

trait Serializable:
  def serialize: String = "serialized"

trait Printable:
  def printName(): Unit = println(s"Name")
  def printValue(): Unit = println(s"Value")

// 创建一个同时是 Person, Serializable, Printable 的类型
class RichPerson(name: String, age: Int)
  extends Person(name, age)
  with Serializable
  with Printable
