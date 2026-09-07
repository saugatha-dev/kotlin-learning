# Chapter 11 - Generics

The main goal is to understand **how one class/function can work safely with different types without loosing type information.**

1. Generics Types
2. Generics Functions
3. Generics Constraints 
4. Variance `in` and `out`
5. Type parameters and type projections
6. Practical Generics Pattern


### 1. Generics Types

Suppose we want a container that stores a value.

Without generics we might write

```kotlin

class Box {
    var value : Any? = null
}

val box = Box()
box.value = "Hello"


var text : String = box.value as String

```

We need a cast because `value` is `Any?` 

Generics solve this

```kotlin

class Box<T>(var value : T)


```

Here T is a **type parameter**

We can create different versions of `Box`

```kotlin

val stringBox = Box("Kotlin")
val intBox = Box(100)

```

Kotlin infers:

```text

stringBox -> Box<String>
intBox -> Box<Int>

```

Now the type information is preserved

```text

val text : String = stringBox.value
val number : Int = intBox.value

```

No cast is needed.

### What does T mean?

T isn't a special type.

It's a placeholder for a type.

When you write 

```text
Box<String>
```

you're essentially saying:

For this particular `Box` replace `T` with `String`

So `Box<T>` becomes `Box<String>`


### Section 2 - Generic Functions

A generic function allows the function itself to work with different types.

For example:

```kotlin

fun <T> printValue(value : T) {
    println(value)
}

```

Here <T> declares a type parameter for the function.

You can call

```kotlin
printValue("Kotlin")  // T = String
printValue(42)        // T = Int
printValue(true)      //  T = true
```


### Section 3 - Generic constraints

Sometimes we don't want `T` be `Any` type.

For example, suppose we want a function that works only with `Number` types.

```kotlin

fun <T : Number> doubleValue(value : T) : Double {
    return value.toDouble() * 2
}
 
```

That constraints 

```text
T : Number
```

means 

**T must be a Number of subtype of Number**

Therefore: 

```text

doubleValue(10)     // Int..OK
doubleValue(3.14)   // Double..OK
doubleValue(100L)   // Long..OK
doubleValue("hello") // String...Not OK.. must be a subtype of Number
```


### Section 4 - Variance `in` and `out`

This is one of the **most important and initially tricky parts of Kotlin Generics.**

The core problem is this 

```text
List<String>
```

Is it a subtype of:  

```text
List<Any>
```

even though, `String` is a subtype of `Any` ?

For Kotlin's read-only `List`, **yes**.

This relationship is called **covariance**.

Kotlin expresses covariance with:

```text
out
```

For example, conceptually:

```kotlin
interface Producer<out T> {
    fun produce() : T
}
```

Because Producer only **produces/returns** T, a Producer<String> can safely be used where Producer<Any> 
is expected.


### Section 5 - Type parameters and Type projections

Now we'll look at how variance affects what you can do with a generic type.

Consider:

```text
Box<T>(var value : T)
```

A `Box<String>` isn't automatically a `Box<Any>` because `Box` is invariant.

Sometimes, however, you don't care about the exact type parameter - you only want to say.

This is a Box of some unknown type.

Kotlin provides **star projections** for this:

```text
Box<*>
```

For example
```kotlin
val box : Box<*> = Box("Kotlin")
```
Here * means:

Some specific type exists, but I don't know what it is.

It is **not** the same as `Any`.


### Section 6 - Practical Generic Pattern

**Pattern - 1: Generic Result wrappers**

A common pattern is wrapping some value in a generic class:

```kotlin

sealed class Result< out  T> {
    data class Success<T>(val data : T) : Result<T>()
    data class Error(val message : String) : Result<Nothing>()
}

```

Then the same `Result` type can represent different kinds of data

```text
val userResult : Result<User> = ...
val usersResult : Result<List<User>> = ...
val textResult : Result<String> = ...
```

The T represents **whatever data the operation produces.**


**Pattern 2: Generic Repository**


```kotlin
interface Repository<T> {
    fun get(): T
}
```

Then 

```kotlin

class UserRepository : Repository<User> {
    orverride fun get() : User {
        
    }
} 


```