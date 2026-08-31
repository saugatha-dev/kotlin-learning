# Chapter 6 — Roadmap

**We'll focus on:**

- Collections in Kotlin
- Creating and working with collections
- Collection transformations
- Grouping and flattening
- Sequences
- Lazy evaluation
- Sequences vs collections
- Building and consuming sequences


**Section 1 — Kotlin Collections**

Kotlin provides familiar collection types:

```kotlin
List
Set
Map
```
But there is one important distinction between

```kotlin
List
MutableList
```

And similarly 

```kotlin
Set 
MutableSet
```

```kotlin
Map
MutableMap
```

1. Read-only vs Mutable

For example

```kotlin
val numbers = listOf(1,2,3)
```

you can read from the list:

```kotlin
println(numbers[0])
println(numbers.size)
```

but you can't do

```kotlin
numbers.add(4)
```

because `List` doesn't provide mutation operations.

A mutable list:

```kotlin
val numbers = mutableListOf(1,2,3)

numbers.add(4)
numbers.remove(2)
```
can be modified.


**2. `val` does not mean immutable**

Consider 

```kotlin
val numbers = mutableListOf(1,2,3)
numbers.add(4)
```
This is perfectly valid.
Why?
Because 

```kotlin
val // reference can't be reassigned
```

It does not mean, object can't be modified

```kotlin
val numbers = mutableListOf(1,2,3)
numbers = mutableListOf(4,5,6)     // IS NOT VALID
numbers.add(4)   // IS VALID
```


**3. `List` does not necessarily mean deeply immutable**

This is an important nuance.

Consider 

```kotlin
val mutable = mutableListOf(1,2,3)
val numbers : List<Int> = mutable
```

Now 

```kotlin
numbers.add(4) // THIS IS NOT ALLOWED
```

because static type is `List<Int>`

But

```kotlin
mutable.add(4) // THIS IS ALLOWED
```

and afterward

```kotlin
println(numbers)
```

will show [1,2,3,4]

WHY?

Because `numbers` and `mutable` refer to the **same underlying object**. 

----

**2. Collections transformations**

We have already mastered the basics of `filter` `map` `find` `first` `any` `all` and `count` so we will 
focus on the operations that add new understandings


1. `flatMap()`

you already know `map` transforms each element into one element.

for example

```kotlin
val numbers = listOf(1,2,3)
val result = numbers.map { 
    listOf(it, it*10)
}
```

The result is:
[[1,10], [2,20], [3,30]]

Notice that now we have `List<List<Int>>`

`flatMap()` performs the mapping **and then flattens the result**

```kotlin
val result = numbers.flatMap {
    listOf(it, it*10)
}
```
result = [1,10,2,20,3,30]

---

### 2. A real world example

Suppose 

```kotlin
data class User(
    val name: String,
    val skills: List<String>
)

val users = listOf(
    User("Alex", listOf("Kotlin", "Java")),
    User("Bob", listOf("Python", "Go"))
)
```

Using

```kotlin

users.map {
    it.skills
}


```

We get [[Kotlin, Java], [Python, Go]]

Using

```kotlin
users.flatMap {
    it.skills
}
```

We get [Kotlin, Java, Python, Go]

That's one of the most useful ways to understand `flatMap()`

---

### 3. flatten()

if you already have nested collections

```kotlin
val nested = listOf(
    listOf(1,2),
    listOf(3,4),
    listOf(5,6)
)
```

you can use: `nested.flaten()` Result: `[1,2,3,4,5,6]`

The difference 

`map + flatten` is essentially what `flatMap` combines into one operation.

Conceptually 

```kotlin
numbers.flatMap {
    
}
```

==

```kotlin
numbers.map {
    
}.flatten {
    
}
```


### 4. groupBy()

`groupBy()` organizes element into groups based on a key.

Example: 

```kotlin

val words = listOf(
    "apple",
    "ant",
    "banana",
    "ball"
)


val result = words.groupBy { 
    it.first()
}

```

result conceptually :

{
    a = [apple, ant]
    b = [banana, ball]
}










