# Chapter - 17 Flow Operators

Chapter 17 goes deeper into how Flow operators transform, combine, control, and consume streams.

### 1. What is a Flow operator?

A Flow operator is an operation that works with a Flow.

Conceptually

```text

Input Flow
    ↓
  Operator
    ↓
Output Flow

```

For example

```text
numbers
    .map { it * 2 }
```

If 

```text
1 → 2 → 3
```

then 

```text
2 → 4 → 6
```

map doesn't immediately execute the Flow. It builds a new *Flow pipeline.*

---

### 2. Two major categories

Intermediate operators

```text
map
filter
onEach
take
drop
transform
```

They generally:

```text
Flow → Flow
```

They don't normally start collection by themselves.

Example

```text
val result = numbers
    .filter { it % 2 == 0 }
    .map { it * 10 }
```

Nothing is collected yet.

---

Terminal operators

Examples

```text

collect
first
toList
reduce
fold

```

They generally

```text
Flow → Result / completion
```

and start execution of the upstream Flow.

```text
numbers
    .filter { it % 2 == 0 }
    .map { it * 10 }
    .collect {
        println(it)
    }
```


```text
[ Data Source ]        <-- Pure Upstream (Origin)
       │
     .map { ... }      <-- Downstream to the Source, but Upstream to .filter
       │
   .filter { ... }     <-- Downstream to .map, but Upstream to .collect
       │
   .collect { ... }    <-- Pure Downstream (Terminal Consumer)

```

Think

```text
Intermediate operators
        ↓
   Build pipeline
        ↓
Terminal operator
        ↓
   Start execution
```


---

### 3. `map`

`map` transforms **each emitted value.**

```text
flowOf(1, 2, 3)
    .map { it * 10 }
```

Conceptually

```text
1 ──map──► 10
2 ──map──► 20
3 ──map──► 30
```
The number of emissions stays the same.

```text
3 inputs → 3 outputs
```

---

### 4. `filter`

`filter` decides whether each value continues.

```text
flowOf(1, 2, 3, 4)
    .filter { it % 2 == 0 }
```

Result:

```text
1 ──X
2 ─────► 2
3 ──X
4 ─────► 4
```
Unlike map, filter can reduce the number of emissions.

---

### 5. `onEach`

`onEach` is useful for performing an action while keeping the value unchanged.

```text
numbers
    .onEach {
        println("Received: $it")
    }
    .map {
        it * 2
    }
```

Mental model:

```text
1
 ↓
onEach → print 1
 ↓
1
 ↓
map
 ↓
2
```

So onEach is particularly useful for:

- logging
- debugging
- side effects

---

### 6. Operator ordering matters

This is extremely important.

These are **not necessarily equivalent:**

```kotlin
numbers
    .filter { it > 10 }
    .map { it * 2 }
```

versus

```kotlin
numbers
    .map { it * 2 }
    .filter { it > 10 }
```

Example:

```text
Input: 3, 6, 12
```

First pipeline:

```text
filter > 10
    ↓
12
    ↓
map ×2
    ↓
24
```

Second

```text
map ×2
    ↓
6, 12, 24
    ↓
filter >10
    ↓
12, 24
```

**The order of operators can change the result.**

---

### 7. `take`

`take(n)` limits how many values are collected.

```kotlin
flowOf(1, 2, 3, 4, 5)
    .take(3)
```

Result:

```text
1 → 2 → 3
```
After the required number of values has been received, the collection ends.

This becomes particularly interesting with an infinite Flow.


### 8. `drop`

`drop(n)` ignores the first n values.


```kotlin
flowOf(1, 2, 3, 4, 5)
    .drop(2)
```

Result:

```text
3 → 4 → 5
```

---

### 9. `transform`

`transform` is more flexible than `map`

With `map` 

```text
one input → one output
```

With `transform`:

```text
one input → zero, one, or multiple outputs
```

For example, conceptually:

```kotlin
transform {
    emit(it)
    emit(it*10)
}
```

Input:

```text
1
```

could produce

```text
1
10
```
So

```text
map
  1 → 10

transform
  1 → 1
  1 → 10
```

The distinction is worth remembering.

---


### 10. Combining Flows

Chapter 17 also deals with combining multiple streams.

Two important operators are

`zip`

Pairs corresponding values.

```text
Flow A: A1 → A2 → A3
Flow B: B1 → B2 → B3

        zip

A1+B1
A2+B2
A3+B3
```
Think of it like matching two lists position-by-position.

---

`combine`

`combine` is different.

It produces a new value whenever either Flow emits, using **the latest value from each Flow.**

Conceptually:

```text
Flow A ───── A1 ───── A2 ─────
              │        │
Flow B ─ B1 ──┴── B2 ──┴──────
              │        │
           combine   combine
```


This is particularly useful for things like UI state:

```text
username + password
        ↓
   form validation
```

---

### Core mental model

Keep this model for Chapter 17:

```text
                    FLOW
                     │
             ┌───────┴────────┐
             │                │
       Transform values   Control values
             │                │
       map / transform    filter / take / drop
             │
             └────────┬───────┘
                      │
                 Combine flows
                      │
                zip / combine
                      │
                      ▼
                 collect()
```

And the most important principle:

### Flow operators build a pipeline; the terminal operator activates it.

---

Key takeaways

1. `map` -> transform each value.
2. `filter` -> allow/reject values.
3. `onEach` -> perform an action without changing the value.
4. `take` -> keep only the first N values.
5. `drop` -> skip the first N values.
6. `transform` -> flexible transformation; can `emit` multiple values per input.
7. Operator order matters.
8. `zip` -> pair corresponding emissions.
9. `combine` -> combine the latest values from multiple Flows.
10. Intermediate operators generally return another `Flow`.
11. Terminal operators starts collection/execution.


