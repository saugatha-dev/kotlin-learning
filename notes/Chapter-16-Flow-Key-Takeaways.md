### 1. Flow represents an asynchronous stream

```text
Flow<T>
```
Can produce multiple values over time.

---

### 2. Flow has a producer and a consumer

```text
Producer → emit() → Flow → collect() → Consumer
```

---

### 3. Flow is cold by default

Creating a Flow doesn't normally execute its producer.

```kotlin
val flow = flow { ... } // doesn't start
```

Collection starts it:

```text
flow.collect { ... }   // starts
```

---

### 4. A cold Flow executes for each collector

Two collectors normally mean two executions of the Flow's producer.

---

### 5. collect() is a terminal suspending operation

It receives the values and waits until collection completes or is cancelled.

---


### 6. Flow operators build pipelines

```text
flow
    .map { ... }
    .filter { ... }
    .collect { ... }
```


Intermediate operators transform the Flow; terminal operators start collection.

---

### 7. Flow doesn't automatically mean parallelism

A Flow is an asynchronous stream, not automatically a multi-threaded pipeline.

---

### 8. Flow supports suspension

A producer can suspend between emissions:

```text
delay(...)
emit(...)
```

without blocking the underlying thread.


### 9. Flow follows coroutine cancellation

Cancelling the collecting coroutine normally cancels the Flow collection and its upstream work.


---

### 10. flowOn controls upstream execution context

It is used to move upstream Flow work to an appropriate dispatcher.

---

### 11. Flow vs Deferred


Deferred<T> → one future result
Flow<T>     → multiple values over time

---

### 12. Flow vs Collection

Collection → values already available
Flow       → values produced over time

---



### 13. Flow vs Sequence

Sequence → synchronous lazy sequence
Flow     → asynchronous stream


```text

                 Flow
                  │
        ┌─────────┴─────────┐
        │                   │
     Producer            Consumer
        │                   │
     emit()              collect()
        │                   │
        └──── values ────────┘
                  │
          values over time
                  │
        ┌─────────┴─────────┐
        │                   │
   Intermediate          Terminal
    operators            operators
   map/filter/etc.       collect/first/etc.
   
   
```




```text


flow { emit(...) }
       │
       ▼
  Intermediate
  map / filter / onEach
       │
       ▼
     Flow<T>
       │
       ▼
   Terminal
 collect / toList / first
       │
       ▼
   Result / completion
   
   
```

**Intermediate operators build a Flow pipeline; terminal operators start/consume the pipeline.**