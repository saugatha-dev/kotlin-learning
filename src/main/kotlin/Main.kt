package org.sau

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val result = words.groupBy {
        it.first()
    }

    println(result)

}

data class User(
    val name: String,
    val skills: List<String>
)

val users = listOf(
    User("Alex", listOf("Kotlin", "Java")),
    User("Bob", listOf("Python", "Go"))
)

val words = listOf(
    "apple",
    "ant",
    "banana",
    "ball"
)
