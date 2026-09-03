package org.sau.exercises.chapter11

fun main() {

//    val box = Box()
//    box.value = "Kotlin"
//    val text : String = box.value as String // we need to cast here
//    println(text)


    val stringBox = Box("Kotlin")
    val intBox = Box(110)


    println(stringBox.value)
    println(intBox.value)
}


//class Box {
//    var value : Any ? = null
//}


class Box<T>(var value : T)

