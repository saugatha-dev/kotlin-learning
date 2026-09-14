package org.sau.exercises.chapter16

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() {
    val count = MutableStateFlow<Int>(0)

    runBlocking {

        launch {
            count.collect {
                println(it)
            }


        }

        delay(500)

        count.value = 1
        count.value = 2


        delay(500)

       launch {
           count.collect {
               println(it)
           }
       }

        delay(500)

        count.value = 3
    }

}
