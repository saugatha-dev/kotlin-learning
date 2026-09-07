package org.sau.exercises.chapter11

import org.sau.User


data class User(val name : String, val email : String? )

fun main() {

//    val box = Box()
//    box.value = "Kotlin"
//    val text : String = box.value as String // we need to cast here
//    println(text)

    val stringBox = Box("Kotlin")
    val intBox = Box(110)


    println(stringBox.value)
    println(intBox.value)

    val user = User("Alex", null)

    printValue(user)
}


//class Box {
//    var value : Any ? = null
//}


class Box<T>(var value : T)

fun <T> printValue(value : T) {
    println(value)
}

interface Producer<out T> {
    fun produce() : T
}

