package org.sau.exercises.chapter06

fun main() {
    val numbers = listOf(1,2,3,4,5,6)

    val (even, odd) = numbers.partition {
        it % 2 == 0
    }

    println(even)
    println(odd)

}