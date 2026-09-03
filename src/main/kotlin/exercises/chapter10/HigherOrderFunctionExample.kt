package org.sau.exercises.chapter10

fun main() {
//    val result = calculate(10, 5, ::add)
//    println(result)


    loadData {
        println("Data load completed!")
    }


}


// call back example
fun loadData(onComplete : () -> Unit) {
    println("loading data....")

    // data loading completed
    onComplete()


    val result = transform(10) { it * 10 }
    val result1 = transform(15) { it + 5 }

    println(result)
    println(result1)


    val addTen = add(10)

    val addResult = addTen(100)
    println(addResult)

}

// higher order function for transformation
fun transform(value : Int, operation : (Int) -> Int) : Int {
    return operation(value)
}


// Functions can compose behavior
fun add(amount: Int): (Int) -> Int {
    return { value -> amount + value }
}



fun createCounter(): () -> Int {
    var count = 0

    return {
        ++count
        count
    }
}

fun add(a: Int, b: Int): Int = a + b

fun calculate(
    a: Int,
    b: Int,
    operation: (Int, Int) -> Int
): Int = operation(a, b)




