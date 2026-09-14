package org.sau.exercises.chapter17

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        getNumberFlowOne().combine(getLetterFlowTwo()) {
            number, letter -> "$number$letter"
        } .collect {
            result -> println(result)
        }
    }

}


fun getNumberFlowOne() = flow {
    emit(1)
    delay(500)
    emit(2)
    delay(500)
    emit(3)
    delay(500)
}

fun getLetterFlowTwo() = flow {
    delay(500)
    emit("A")
    delay(500)
    emit("B")
    delay(500)
    emit("C")
}