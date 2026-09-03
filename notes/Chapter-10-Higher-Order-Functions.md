# Higher Order Functions - Lambdas as parameters and return values

1. Higher-order functions
2. Functions as parameters
3. Functions as return values
4. Working with function types
5. Lambdas, anonymous functions and function references
6. Practical Higher order function patterns

### Section - 1: Higher-Order functions

A **higher-order function** is a function that does at least one of these

1. Takes another function as a parameter
2. Returns a function
3. Or both

For example

```kotlin

fun calculate(a : Int, b : Int, operation: (Int, Int) -> Int) : Int {
    return operation(a, b)
}

```

Here `operation` is a function which takes two `Int` values and returns a `Int`

We can call it like this 

```kotlin

val rsult = calculate(10, 15) {
    x, y -> x+y
}

```

The important idea is that `calculate()` does not know **which operation** will be performed. The caller supplies the operation.

We could therefore do

```kotlin
calculate(10, 5) { x, y -> x + y }  // 15
calculate(10, 5) { x, y -> x - y }  // 5
calculate(10, 5) { x, y -> x * y }  // 50
```
So the function becomes configurable.

### Ordinary vs Higher-Order function

Ordinary function:

```kotlin
fun add(a: Int, b: Int): Int {
    return a + b
}
```

Higher-order function

```kotlin
fun calculate(
    a: Int,
    b: Int,
    operation: (Int, Int) -> Int
): Int {
    return operation(a, b)
}
```
The key difference is that `calculate()` receives a function as data.


### Section 2 - Functions as Parameters


Most common use of higher-order functions: **passing behavior as a parameter**

Consider 

```kotlin

fun process(
    value: Int,
    transform: (Int) -> Int
): Int {
    return transform(value)
}

```

We can use it with different behaviors

```kotlin
val doubled = process(10) { it * 2 }
val squared = process(10) { it * it }
```


### Section 3 : Functions as return values

Kotlin also allows a function to **return another function**

1. A function can return a function

For example

```kotlin

fun getMultiplier(factor : Int) : (Int) -> Int {
    return {
        number -> factor * number
    }
}
 
```


Notice the return type

```text
(Int) -> Int
```
So, getMultiplier() does not return an Int. It returns a **function**.

We can use it like this:

```kotlin
val double = getMultiplier(2)
println(double(10))  // 20
```

Conceptually

```text
getMultiplier(2)
      ↓
returns { number -> number * 2 }
      ↓
double
      ↓
double(10)
      ↓
20
```

Why is this useful?

It allows us to create specialized functions dynamically

```kotlin
val double = getMultiplier(2)
val triple = getMultiplier(3)
val tenTimes = getMultiplier(10)

double(5)    // 10
triple(5)    // 15
tenTimes(5)  // 50
```

The same `getMultiplier()` creates different functions based on the supplied `factor`


### Section 4 - Working with function types

**1. Function types are types**

Just like 

```kotlin
val age: Int = 44
val name: String = "Alex"
```
you can declare a variable whose type is a function:

```kotlin
val square : (Int) -> Int = {
    x -> x*x
}

square(5)
```


**2. Function types can be nullable**

You can make the function itself nullable

```kotlin
val operation : ((Int) -> Int)? = null 
```

This means, either operation contains `(Int) -> Int` or it contains `null`

you could safely call

```text
operation?.invoke(5)
```

**3. invoke() vs ()**

A function value can be called in two equivalent ways

square(5) or square.invoke()


### Section 5 - Lambdas, Anonymous functions and function reference

1. Lambda expressions

A lambda is an anonymous function written as an expression.

```kotlin

val square : (Int) -> Int = {x -> x*x}

```

it has no function name, 





### Section 6 - Practical Higher Order Function Patterns

This section brings together what we've learned so far and connects it to real Kotlin/Android programming.

### 1. CallBacks

One of the most common uses of higher-order functions is **a callback.**

A callback is essentially :

```text

Give me a function, and I'll call it later when something happens.

```

For example

```kotlin
fun loadData(onComplete : () -> Unit) {
    println("loading data...")
    
    // Imagine some works happens here
    
    onComplete()
}
```
 
you can use it like 

```kotlin

loadData {
    println("Data loaded!")
}

```

Output:

```text
Loading data...
Data loaded!
```

The important part is that `loadData()` doesn't need to know **what should happen after data is loaded.**

The caller decides 

```kotlin
loadData {
    println("Update UI")
}
```

or

```kotlin
loadData {
    println("Show success message")
}
```

or

```kotlin
loadData {
    println("Navigate to next screen")
}
```

This is a very common pattern in Android.

---


### 2.Higher-order functions for transformation

You can also create reusable processing functions.

```kotlin
fun transform(value : Int, operation : (Int) -> Int) : Int {
    return operation(value)
}


val result1 = transform(10) { it * 2 }
val result2 = transform(10) { it + 5 }
```


The mechanism stays the same while behavior changes.


This is one of the major benefits of higher order functions.

```text
Separate what to do from how to do it.
```

### 3. Functions can compose behavior

Because functions are values, one function can produce another function.

For example:

```kotlin

fun add(amount : Int) : (Int) -> Int {
    return {
        value -> amount + value
    }
}


val addTen = add(10)

println(addTen(5))  // 15

```


This combines the idea of


- function as a parameter
- function as a return value
- closures


     
