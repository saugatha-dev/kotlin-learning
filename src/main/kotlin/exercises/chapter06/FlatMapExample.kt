package exercises.chapter06



val numbers = listOf(1,2,3)

data class User(
    val name: String,
    val skills: List<String>
)

val users = listOf(
    User("Alex", listOf("Kotlin", "Java")),
    User("Bob", listOf("Python", "Go"))
)


fun main() {
    val result = users.map {
        it.skills
    }

    println(result)


    val resultFlatMap = users.flatMap {
        it.skills
    }

    println(resultFlatMap)

//    val result = numbers.flatMap {
//        listOf(it, it*10)
//    }

//    println(result)

//    val result = numbers.map {
//        it*10
//    }
//
//    println(result)
}