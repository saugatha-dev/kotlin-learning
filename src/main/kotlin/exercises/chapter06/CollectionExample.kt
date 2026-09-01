package org.sau.exercises.chapter06

fun main() {
    val result = listOf(1,2,3,4)
        .map {
            println("map: $it")
            it*10
        }
        .filter {
            println("filter: $it")
            it > 20
        }

    println(result)
}