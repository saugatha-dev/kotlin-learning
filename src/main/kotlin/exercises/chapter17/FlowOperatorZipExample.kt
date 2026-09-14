package org.sau.exercises.chapter17

import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.zip
import kotlinx.coroutines.runBlocking


fun main() {
    runBlocking {
        getNumbersFlowOne().zip(getLettersFlowTwo()) { number, letter ->
            "$number$letter"
        }.collect { result ->
            println(result)
        }
    }
}

fun getNumbersFlowOne() = flow {
    emit(1)
    emit(2)
    emit(3)
}

fun getLettersFlowTwo() = flow {
    emit("A")
    emit("B")
    emit("C")
    emit("D")
}