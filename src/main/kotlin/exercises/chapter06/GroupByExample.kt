package org.sau.exercises.chapter06

val words = listOf(
    "apple",
    "ant",
    "banana",
    "ball"
)

fun main() {
    val result = words.groupBy {
        it.first()
    }

    println(result)
}