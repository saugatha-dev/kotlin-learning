package org.sau.exercises.chapter17

import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        getNumbersFlow()
            .transform {
                emit(it)
                emit(it*10)
            }
            .collect {
                println("final: $it")
            }
    }
}

fun getNumbersFlow() = flow {
    emit(1)
    emit(2)
    emit(3)
}