# Coroutines

### 1. Coroutine ≠ Thread

This is probably the most important concept

```text
Thread
  └── executes coroutines

Coroutine
  └── represents a suspendable computation
```

A coroutine is a **unit of work**, while a thread is a resource that executes that work.


A coroutine can

```text
Thread 1
   ↓
execute
   ↓
suspend
   ↓
Thread 2
   ↓
resume
```

So, a coroutine is not tied to a particular thread.

----

### 2. Coroutines provide lightweight concurrency

Creating thousands of coroutines in much cheaper than creating thousands of threads.

```kotlin
repeat(100_000) {
    launch {
        // work
    }
}
```

The dispatcher can schedule these coroutines onto a relatively small number of threads.
The important distinction:

**Many coroutines can share a small number of threads.**

---


### 3. `suspend` means "can suspend", not run asynchronously

This is a common misunderstanding

```kotlin
suspend fun fetchData() {
    // ...
}
```

suspend means the function can **suspend the coroutine without blocking the underlying thread**

It does not automatically mean:

- a new thread
- background execution
- parallel execution
- asynchronous execution

For example: 

```text
delay(1000)
```    

suspends the coroutine but doesn't block the thread.


---

### 4. Suspension is different from blocking
This distinction is fundamental.

**Blocking:**

```text
Thread.sleep(1000)
```

The thread is occupied for one second.

**Suspending**

```text
delay(1000)
```

The coroutine pauses and the thread can execute other work.

```text
Blocking

Thread ───────[waiting]────────►


Suspending

Coroutine ────[suspended]──────►
Thread     ─── other work ─────►
```

---

### 5. Coroutine builders define coroutine execution

The important builders are:

```text

launch { ... }
async { ... }
runBlocking { ... }

```

`launch` 
Starts a coroutine and returns a `Job`

```kotlin
val job = launch {
    doSomething()
}
```

Use when you don't need a return value.

`async` 
Starts a coroutine and returns a `Deferred<T>`.

```kotlin
val deferred = async {
    calculateSomething()
}

val result = deferred.await()
```

Use when you want a result.


`runBlocking` 
Bridges blocking code and coroutine code.

```kotlin
fun main() = runBlocking {
    launch {
        // coroutine
    }
}
```

It blocks the current thread until its coroutine work completes.

It is mainly useful at boundaries such as examples, tests or a main function - not as a general replacement for `launch`


### 6. Structured concurrency

Coroutines should have a well-defined parent-child relationship.

```text
Parent coroutine
│
├── Child coroutine
├── Child coroutine
└── Child coroutine
```

The parent controls the lifetime of its children.

This gives you:

- predictable lifetime
- automatic cancellation
- error propagation
- easier resource management

Instead of 

```text
create coroutine
create another coroutine
forget about both
```

you structure them within a scope.


### 7. CoroutineScope controls coroutine lifetime

A scope defines:

**How long these coroutines are allowed to live**

For example

```kotlin

scope.launch {
    ...
}

```

When the scope is cancelled, it's child coroutines are cancelled too.

This is particularly important for Android.


For example

```text
Activity
   │
   └── CoroutineScope
          │
          ├── coroutine
          └── coroutine
```

When the lifecycle ends, the associated scope can cancel its coroutine.


---


### 8. Coroutine context contains important execution information

A coroutine has a `CoroutineContex`

It can contain things such as

```text
CoroutineContext
├── Job
├── Dispatcher
├── CoroutineName
└── other elements
```

The context determines important aspect of the coroutine's behavior.

---


### 9. Dispatchers determine where coroutine code executes

The major dispatchers are:

```kotlin

Dispatchers.Default
Dispatchers.IO
Dispatchers.Main

```

Conceptually:

```text
| Dispatcher | Typical use             |
| ---------- | ----------------------- |
| `Main`     | UI work                 |
| `Default`  | CPU-intensive work      |
| `IO`       | Blocking I/O operations |

```

The important point:

Dispatchers != Coroutine

A dispatcher determines which threads are used to execute the coroutine.

----

### 10. A coroutine can move between threads

```kotlin
launch(Dispatchers.Default) {
    println(Thread.currentThread().name)

    delay(100)

    println(Thread.currentThread().name)
}
```

The output could be 

```text
DefaultDispatcher-worker-1
DefaultDispatcher-worker-2
```

Same coroutine.

Different threads.

Why does this work?

Because the coroutine's **continuation/state** allow it is to suspend and resume later.

Therefore,

**Don't associate coroutine-local state with particular thread.**

---

### 11. One coroutine executes sequentially

Even if a coroutine move between threads, its own execution isn't simultaneously running on two threads.

For example:

```kotlin

launch {
    step1()
    step2()
    step3()
}

```

The logical order remains same 

```text
step1 -> step2 -> step3
```

It may be 

```text

Thread 1 → step1
             ↓
          suspend
             ↓
Thread 2 → step2
             ↓
          suspend
             ↓
Thread 1 → step3

```


But not:

```text
Thread 1 → step2
Thread 2 → step3
        simultaneously
```

for that same coroutine.


### 12. Coroutine-local state is different from shared mutable state

If data is effectively owned by one coroutine, you don't have concurrent access from multiple coroutines.

But:

```text

var counter = 0

launch {
    counter++
}

launch {
    counter++
}

```

has shared mutable state.

Now two coroutines may access counter concurrently.

Therefore

**Coroutines make concurrency easier, but they don't magically eliminate concurrency problems.**

You still need appropriate synchronization or concurrency-safe structures when multiple coroutines share mutable state.


---


### 13. Cancellation is cooperative

Coroutine cancellation generally works through cooperation.

Suspending functions such as:

```text
delay()
```

are cancellation-aware.

You can also check:

```text
isActive
```

or use cancellation-aware operations.

Important idea:

```text
Cancelling a coroutine doesn't forcibly kill a thread.
```

### 14. Cancellation propagates through the coroutine hierarchy

Suppose 

```text
Parent
│
├── Child A
│
├── Child B
│
└── Child C
```

If the parent is cancelled:

```text
Parent ✕
│
├── Child A ✕
├── Child B ✕
└── Child C ✕
```
This is another major benefit of structured concurrency.

### 15. async is about concurrent computation + result

For example:

```text
val user = async {
    loadUser()
}

val posts = async {
    loadPosts()
}

val result = user.await() to posts.await()
```


The two operations can execute concurrently.

Conceptually

```text
             parent
             /    \
            /      \
      loadUser   loadPosts
          │          │
          └────┬─────┘
               ↓
             await
```



### Final model

```text

CoroutineScope
  │
  └── CoroutineContext (Element Map)
        │
        ├── Job ───────────────► Manages coroutine lifecycle
        │
        └── CoroutineDispatcher ► Dispatches execution
                                      │
                                      ▼
                                Thread Pool
                              ┌───────────────┐
                              │   Thread 1    │
                              ├───────────────┤
                              │   Thread 2    │
                              └───────────────┘
                                      │
                                      ▼
                                ┌───────────┐
                                │ Coroutine │
                                │           │
                                │ Execute   │
                                │    ↓      │
                                │ Suspend   │ ──► Thread released
                                │    ↓      │
                                │ Resume    │ ◄── may use Thread 2
                                └───────────┘


```



```text

CoroutineScope
  │
  └── CoroutineContext
        │
        ├── Job
        │     └── lifecycle
        │
        └── CoroutineDispatcher
              └── dispatches execution
                    │
                    ▼
                Thread Pool
              ┌───────────┐
              │ Thread 1  │
              │ Thread 2  │
              │ Thread 3  │
              └───────────┘
                    ▲
                    │
                 Coroutine
                    │
              ┌─────┴─────┐
              │           │
           Execute      Suspend
                          │
                    releases thread
                          │
                       Resume
                          │
                    may use another
                       thread


```


