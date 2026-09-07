package org.sau.exercises.chapter14

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

suspend fun slowlyAddNumbers(a: Int, b:Int) : Int {
    log("Waiting a bit before calculating $a and $b")
    delay(1000.milliseconds * a)
    return a + b
}

fun main() = runBlocking {
    log("Starting the async computation")
    val myFirstDeferred = async {
        slowlyAddNumbers(10, 10)
    }

    val mySecondDeferred = async {
        slowlyAddNumbers(14,15)
    }

    log("Waiting for the deferred value to be available")
    log("the first result = ${myFirstDeferred.await()}")
    log("the second result = ${mySecondDeferred.await()}")
}