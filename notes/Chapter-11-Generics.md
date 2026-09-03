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

