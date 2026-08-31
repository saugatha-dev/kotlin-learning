package exercises.chapter06



val numbers = listOf(1,2,3)


fun main() {
    val result = numbers.flatMap {
        listOf(it, it*10)
    }

    println(result)
}