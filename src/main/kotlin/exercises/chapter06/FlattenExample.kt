package org.sau.exercises.chapter06

val nested = listOf(
    listOf(1, 2),
    listOf(3, 4),
    listOf(5, 6)
)

fun main() {
    val result = nested.flatten()

    println(result)
}