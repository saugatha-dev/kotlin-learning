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


The result is a:

```kotlin
Map<Char, List<String>>
```

### 5. Partition()

`partition()` divides a collection into **two lists** based on a condition.

```kotlin
val numbers = listOf(1, 2, 3, 4, 5)

val (even, odd) = numbers.partition { 
    it % 2 == 0
}

```

Result:

even = [2,4]
odd = [1,3,5]

This is particularly convenient when you specifically want **matching and non-matching elements.**


### 6. associate()

`associate()` converts collection elements in `map`

For example 

```kotlin
data class User(
    val id: Int,
    val name: String
)

val users = listOf(
    User(1, "Alex"),
    User(2, "Bob")
)
```

We can create 

```kotlin
val usersById = users.associate {
    it.id to it.name
}
```

Result:

{
1 = Alex,
2 = Bob
}


Type: `Map<Int, String>`



## Sequences and Lazy Evaluations

So far we've mostly worked with regular collections:

```kotlin
val numbers = listOf(1,2,3,4,5)
```

When we perform operations such as `map()` and `filter()` on a collection, the operations are generally performed eagerly.


### 1. Eager evaluation

Consider 

```kotlin
val result = listOf(1,2,3,4)
    .map { 
        println("map: $it")
        it*10
    }
    .filter { 
        println("filter: $it")
        it > 20
    }
```

The `map()` operation process the **entire collection first:** 

```text
map: 1
map: 2
map: 3
map: 4
```

giving [10,20,30,40]

Then `filter()` process that result:

```text
filter: 10
filter: 20
filter: 30
filter: 40
```

Final result = [30, 40]

```text
Collection
    ↓
map ALL elements
    ↓
intermediate List
    ↓
filter ALL elements
    ↓
final List

```

---

### 2. Sequences are lazy

A Sequence behaves differently.

You can convert a collection into a sequence:

```kotlin
val result = listOf(1, 2, 3, 4)
    .asSequence()
    .map {
        println("map: $it")
        it * 10
    }
    .filter {
        println("filter: $it")
        it > 20
    }
```

At this point, **nothing necessarily gets processed yet.**

Why?

Because map() and filter() on a Sequence are lazy intermediate operations.

The sequence describes what should happen, but doesn't immediately execute it.

You need a terminal operation: `.toList()`.So

```kotlin
val result = listOf(1, 2, 3, 4)
    .asSequence()
    .map {
        println("map: $it")
        it * 10
    }
    .filter {
        println("filter: $it")
        it > 20
    }
    .toList()
```

Now evaluation happens.

But here's the important difference.
Instead of:

```text
map all → filter all
```

the sequence processes elements through the entire pipeline:

```text
1 → map → filter
2 → map → filter
3 → map → filter
4 → map → filter
```

So the output is:

```text
map: 1
filter: 10

map: 2
filter: 20

map: 3
filter: 30

map: 4
filter: 40
```

Result:

```text
[30, 40]
```

---

### 3. Intermediate vs terminal operations 

This distinction is critical.

Intermediate operations

They return another `Sequence` and are lazy:

```text
map()
filter()
take()
drop()
```

for example

```kotlin
sequence 
    .map{  }
    .filter{ }

```

Nothing has necessarily evaluated yet.

### Terminal Operations

They actually consume or evaluate the sequence:

```text
toList()
count()
first()
find()
any()
all()
```

For example

```text
sequence
    .map {}
    .filter{}
    .toList()
```

`toList()` triggers the evaluation.

Think

```text

Intermediate
     ↓
build pipeline
     ↓
Terminal
     ↓
execute pipeline

```

### 4. Why laziness can be useful

Consider 

```kotlin
val result = (1..1_000_000)
    .asSequence()
    .map { it * 2 }
    .filter { it > 100 }
    .take(5)
    .toList()
```

A sequence doesn't need to transform all one million elements before producing the first five matching results.


It can effectively work like:

```text
1 → map → filter → doesn't match
2 → map → filter → doesn't match
...
51 → map → filter → matches
52 → map → filter → matches
...
```

Once it has found five matching elements, take(5) allows evaluation to stop.

That's one major advantage of lazy sequences.


### 5. Collection vs Sequence

A useful mental model:

Collection 

```text
map entire collection
       ↓
create intermediate collection
       ↓
filter entire collection
       ↓
create another collection
```

Sequence

```text
element
   ↓
map
   ↓
filter
   ↓
next element
   ↓
map
   ↓
filter
```

Sequences can therefore avoid unnecessary intermediate collections and can stop early when a terminal operation allows it.




## Kotlin Sequence Pipeline — Summary

**1. `asSequence()` makes the pipeline lazy**

```kotlin

val result = numbers
    .asSequence()
    .filter { ... }
    .map { ... }

```

At this point, nothing is executed.

filter() and map() are intermediate operations.

**2. A terminal operation starts evaluation**

```text
.toList()
.find()
.all()
.any()
.count()
```

The terminal operation drives the evaluation.

**3. Elements travel through the chain one at a time**

Consider

```kotlin
(1..10)
    .asSequence()
    .filter { it % 2 == 0 }
    .map { it * 10 }
    .take(3)
    .toList()
```

Don't imagine:

```text
filter entire list
      ↓
create list
      ↓
map entire list
      ↓
create list
      ↓
take 3
```

Instead think

```text
1 → filter  No → next
2 → filter  Yes → map → take → keep 20
3 → filter  No → next
4 → filter  Yes → map → take → keep 40
5 → filter  No → next
6 → filter  Yes → map → take → keep 60
```

take(3) now has 3 elements, so evaluation stops.

Final 

```text
[20, 40, 60]
```


**(IMPORTANT)4. If an operation rejects an element, move to the next source element**

For:

```text
filter { it % 2 == 0 }
```
we get:

```text
1 → filter → false → discard → next source element
2 → filter → true  → continue to next operation
```


**5. take(n) works at its position in the chain**

This

```text
filter { even }
.take(3)
```

Means

Keep the first 3 elements that survive the filter.

Result:

```text
[2,4,6]
```

But

```text
.take(3)
.filter { even }
```

Result [2]

So **operation order matters.**

**6. Short-circuiting can stop the pipeline early**

Some terminal operations don't need the entire source.


```text
.first()
.find { ... }
.any { ... }
.all { ... }
```


For example:

```text
(1..1_000_000)
    .asSequence()
    .find { it > 100 }
```

Evaluation

```text
1 → false
2 → false
...
100 → false
101 → true → STOP
```

It doesn't process the remaining 999,899 elements.

### The complete mental picture

Think of a Sequence as a conveyor belt:

```text
                         ┌─ filter
                         ↓
SOURCE → element → filter → map → take → TERMINAL
           ↑
           │
       next element
```


For every source element:


```text
Take next element
       ↓
First operation
       ↓
If accepted → next operation
       ↓
If rejected → discard
       ↓
Get next source element
```

And the **terminal operation** determines **when the whole process is finished.**

### The 5 rules to remember

1. `asSequence` -> **lazy pipeline**
2. **Intermediate operations** -> **don't execute immediately**
3. **Terminal operation** -> **starts evaluation**
4. **Elements flow through the pipeline one at a time.**
5. **take() and short-circuiting terminal operations can stop evaluation early.**


**Intermediate short-circuiting:**
```text
take
takeWhile
```

**Terminal short-circuiting:**
```text
first
first { }
find 
any 
all
none
contains
indexOf
indexOfFirst
```


