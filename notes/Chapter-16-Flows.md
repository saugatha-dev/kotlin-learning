# Chapter 16 - Flows

**How can a coroutine produce multiple values over time, while allowing the consumer to process those values asynchronously?**


This is where **Kotlin Flows** comes in.

### 1. Why do we need Flow?

With a normal function, you usually return **one value.**

```kotlin
fun getUser(): User {
    return user
}
```

But a real applications need a sequence of values over time.

```text
Database
   ↓
User data
   ↓
changes
   ↓
new user data
   ↓
changes again
   ↓
new user data
```

An Android UI might need to observe 
- Database changes
- network updates
- search results
- sensor readings
- downloading progress
- UI state


We don't want to repeatedly ask

```kotlin
getUser()
getUser()
getUser()
```

We want something that can **emit values whenever they become available.**

That's the role of `Flow`


### What is a Flow?

A `Flow<T>` represents an **asynchronous stream of values.**

For example:

```kotlin
fun numbers(): Flow<Int> = flow {
    emit(1)
    emit(2)
    emit(3)
}
```

Conceptually

```text
Flow<Int>
   │
   ├── 1
   ├── 2
   └── 3
```

Unlike a normal function that returns one value:

```text
fun getNumber(): Int
```

a Flow can produce:

```text
1 → 2 → 3 → ... → many values over time
```

---

### 3. Flow is asynchronous

Suppose 

```kotlin
fun numbers(): Flow<Int> = flow {
    delay(1000)
    emit(1)

    delay(1000)
    emit(2)

    delay(1000)
    emit(3)
}
```

The values arrive over time:

```text

time
 ↓

0s ───────────────
                  │
1s                1
                  │
2s                2
                  │
3s                3

```

The coroutine can **suspend** between emissions.

The thread doesn't have to remain blocked.

**Suspension doesn't mean blocking**.


### 4. Flow has two sides: Producer and Consumer

This is one of the most important concepts

### Producer

Creates/emit values

```text
flow {
    emit(1)
    emit(2)
    emit(3)
}
```

### Consumer

Collects those values

```text
numbers().collect { value ->
    println(value)
}
```
Mental model

```text
       Producer
          │
          │ emit()
          ↓
        Flow
          │
          │ collect()
          ↓
       Consumer
```

So, `emit()` **produces  values** `collect()` **consumes them.**

---


### 5 Flow is cold by default


Consider

```text

val numbers = flow {
    println("Flow started")
    emit(1)
    emit(2)
}


```

Nothing happens yet.

The flow does not start producing values simply because you created it.

It starts when somebody **collects** it.

```text
numbers.collect {
    println(it)
}
```

Then 

```text
collect()
   ↓
Flow starts
   ↓
emit(1)
   ↓
emit(2)
   ↓
Flow completes
```

That's the **cold Flow.**

Mental model

Think of a Flow as a recipe, not the already-cooked food.

Creating the Flow:

```text
val flow = flow { ... }
```
is like writing the recipe

Collecting it 

```text
flow.collect { ... }
```

is actually cooking it


---


### 6. Every collector can trigger the Flow again

Consider

```kotlin

val numbers = flow {
    println("producing")
    emit(1)
    emit(2)
}

```

Then 

```text
numbers.collect { println("Collector 1: $it") }

numbers.collect { println("Collector 2: $it") }
```


A cold Flow normally executes its producer **for each collector.**

Conceptually

```text
Collector 1
    ↓
Flow executes
    ↓
1, 2


Collector 2
    ↓
Flow executes again
    ↓
1, 2
```
So Flow isn't automatically a shared stream.

We'll later encounter **StateFlow** and **SharedFlow**, which behave differently.


### 7. collect() is a suspending operation

Consider 

```text
numbers.collect { value ->
    println(value)
}
```

collect() is a suspending terminal operation.

The calling coroutine remains suspended while the Flow is being collected.

This means

```text
Coroutine
   ↓
collect()
   ↓
receives values
   ↓
Flow completes
   ↓
collect() returns
   ↓
Coroutine continues
```
This is similar to await() from Chapter 14, but the concepts are different:

- await() waits for one result from a Deferred.
- collect() processes multiple values from a Flow.

---


### 8. emit() and collect() are sequential by default

Consider

```text
flow {
    emit(1)
    emit(2)
    emit(3)
}.collect { value ->
    println(value)
}
```
The basic relationship is:

```text
emit(1)
   ↓
collect 1
   ↓
emit(2)
   ↓
collect 2
   ↓
emit(3)
   ↓
collect 3
```

A Flow doesn't automatically mean that producer and consumer execute independently in parallel.

This is important.

**Flow provides asynchronous streams; it does not automatically mean parallel execution.**


### 9. Flow is coroutine based

Flow fits naturally into the coroutine system

```text
suspend fun getNumbers() {
    flow {
        emit(1)
        emit(2)
    }.collect {
        println(it)
    }
}
```


So your mental model can now become:

```text
Coroutine
   │
   └── collects Flow
             │
             ├── value 1
             ├── value 2
             └── value 3
```


### 10. Flow Operators

One of Flow's biggest strengths is that you can transform values.

For example

```text
numbers
    .map { it * 2 }
    .filter { it > 2 }
    .collect {
        println(it)
    }
```

Conceptually

```text
Original Flow
    │
    ↓
map
    │
    ↓
filter
    │
    ↓
collect
```

This is similar to Kotlin collections:

```text
list
    .map { ... }
    .filter { ... }
```

But Flow operators work with an asynchronous stream.


### 11. Intermediate vs terminal operators

This distinction is important.

### Intermediate Operators

Examples

```text
map 
filter 
onEach
```
They transform or observe the Flow.

```text
numbers.map { it * 2 }
```


They generally return another flow.

### Terminal Operators

Examples

```text
collect
first
toList
reduce
```

They actually **start collection** and produce a result or complete the collection.

For example:

```text

numbers
    .map { it * 2 }
    .filter { it > 5 }
    .collect {
        println(it)
    }
    
```

The pipeline doesn't actually run until the terminal operation:

collect()


---


### 12. Flow Builders

The most important builder you will encounter is:

```text
flow { }
```

Example:

```kotlin

val numbers = flow {
    emit(1)
    emit(2)
    emit(3)
}


```

Inside the `flow { }` block, you can use suspension:

```text

val numbers = flow {
    delay(1000)
    emit(1)
    delay(2000)
    emit(2)
}

```

This makes Flow especially useful for asynchronous sources.

---

### 13. Flow cancellation

Flow is integrated with coroutine cancellation.

Suppose 

```text

flow {
    repeat(100) {
        emit(it)
        delay(100)
    }
}

```

If the collecting coroutine is cancelled:

```text

Collector cancelled
       ↓
Flow collection cancelled
       ↓
Producer stops


```

This is another benefit of structured concurrency.
You don't generally need to manually tell every Flow producer:

"Please stop because this screen is disappear"

If the Flow collection belongs to a cancelled coroutine scope, cancellation can propagate naturally.

This becomes extremely important in Android.

### 14. Flow and backpressure

Here's an important real-world problem.

Imagine:

```text
Producer
  ↓
1000 values/sec
```

But

```text
Consumer
  ↓
10 values/sec
```

The producer is much faster.

Flow has mechanisms/operators for dealing with this relationship.

You'll encounter concepts such as:

- buffer
- conflate
- collectLatest

They answer slightly different questions about what to do when values arrive faster than the consumer processes them.

---

### 15. Flow context and flowOn

Another important concept is where the Flow's upstream work executes.

For example:

```text
flow {
    // expensive work
    emit(data)
}
    .flowOn(Dispatchers.IO)
```
flowOn changes the coroutine context for the upstream portion of the Flow.

Conceptually:

```text
             flowOn(IO)
                 │
Producer ────────┤
                 │
                 ↓
             Consumer
                 │
          Collector context
```


This becomes particularly useful for things like:

```text
Database / Network
        ↓
    Flow producer
        ↓
      UI
```


You can perform the upstream work on an appropriate dispatcher while collecting in the caller's context.


---


### 16. Flow vs Collection

The distinction is extremely useful

#### Collection

```text
val numbers = listOf(1, 2, 3)
```

The values already exists

```text
[1, 2, 3]
```

#### Flow

```kotlin
val numbers = flow {
    emit(1)
    emit(2)
    emit(3)
}
```
The values are produced over time.

```text
time →
1 → 2 → 3
```


So

**Collection = existing values**
**Flow = values produced asynchronously over time**

---

### 17. Flow vs Sequence

This comparison is also useful.
Both can represent a sequence of values, but their purpose differs.

```text
Sequence<T>
```
is mainly for synchronous lazy computation.

```kotlin
Flow<T>
```

is for asynchronous streams.

```text
Sequence
1 → 2 → 3
(synchronous)


Flow
1 → wait → 2 → wait → 3
(asynchronous)
```


### 18. Flow vs Deferred

Deferred<T>

Represents one future result:

```text
async
 ↓
Deferred<T>
 ↓
one result
 ↓
await()
```


Flow<T>

Represents multiple values over time:

```text
Flow<T>
 ↓
1
 ↓
2
 ↓
3
 ↓
...
collect()
```

A useful mental model:

**Deferred = one future value**

**Flow = many values over time**













