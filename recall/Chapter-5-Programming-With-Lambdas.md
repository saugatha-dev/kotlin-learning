# Chapter 5 - Programming with Lambdas

Key Concepts Learned in this chapter

- What is lambda 
- Lambda type
- how lambda is used in Higher Order Functions
- Scope functions with lambdas / lambdas with receiver 


**What is lambda?**

Lambda is a block of code which can be stored in a variable or can be used as an argument in
higher order functions

```kotlin
val add = {x : Int , y : Int -> x + y }
val sum = add(10,5)
```
In above example, variable `add` stored the lambda function which is later called with two arguments 10 and 5.


**Lambda Type**

Lambda type can be specified following way

(input arguments type separated with comma) -> return type

Type in above example is =>  `( Int, Int ) -> Int`


**How lambda is used in Higher Order Functions**

```kotlin

fun calculate(a : Int, b : Int, operation : (Int, Int) -> Int) : Int {
    return operation(a,b)
}


val result = calculate(10, 15) {
    x, y -> x*y
}

```


**Scope functions with lambda or lambdas with receiver**

Following are scope functions

----------------------------------------
| Name | Lambda Style  | Return Value
-------|---------------|-----------------
| apply | this receiver | original object
| also  | it parameter  | original object
| let   | it parameter  | lambda result 
| with  | this receiver | lambda result 
| run   | this receiver | lambda result 




