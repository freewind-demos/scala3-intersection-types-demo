# Scala3 交叉类型示例

## 简介

展示 Scala 3 的交叉类型（Intersection Types），用 `&` 表示类型 A 和类型 B 的交集。

## 基本原理

交叉类型 `A & B` 表示一个类型同时是 A 和 B，即同时具有 A 和 B 的所有特性。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 联合类型 vs 交叉类型

- **联合类型** `A | B`：值可以是 A 或 B
- **交叉类型** `A & B`：值同时是 A 和 B

### 使用交叉类型

```scala
val person: Person & Serializable = new Person("Alice", 30)
```

这个变量的类型同时是 Person 和 Serializable，可以调用两个类型的方法。

### 交叉类型的使用场景

1. **约束泛型**：要求类型同时满足多个约束
2. **组合 traits**：同时扩展多个 traits
3. **类型推导**：精确表达复杂的类型关系

### 泛型约束

```scala
def process[T <: Person & Printable](t: T): Unit =
  t.printName()
  t.printValue()
```

要求 T 必须是 Person 和 Printable 的子类型。

## 关键代码详解

```scala
val person: Person & Serializable = Person("Alice", 30)
```
声明一个同时是 Person 和 Serializable 类型的变量。

```scala
def process[T <: Person & Printable](t: T): Unit
```
泛型参数要求同时是 Person 和 Printable 的子类型。
