package org.sau.exercises.chapter14

private var zeroTime = System.currentTimeMillis()

fun log(message: Any?) =
    println("${System.currentTimeMillis() - zeroTime} "+
            "[${Thread.currentThread().name}] $message")