package org.sau.exercises.chapter14

import kotlinx.coroutines.*
import kotlin.time.Duration.Companion.milliseconds

fun main() {
    runBlocking {
        log("The first, parent, coroutine starts")

        launch {
            log("The second coroutine starts and it is ready to be suspended")
            delay(100.milliseconds)
            log("The second coroutine is resumed")
        }


        launch {
            log("The third coroutine can run in the meantime")
        }

        log("The first coroutine has launched two more coroutines")
    }
}
