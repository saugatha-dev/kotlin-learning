package org.sau.exercises.chapter16

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking


// Cold Flow
fun main() {
//    runBlocking {
//        getNumbers()
//    }


    runBlocking {
        numbers.collect { println(it) }
    }

}


val numbers = flow {
    println("Flow started") // not executed yet
    emit(1)
    emit(2)
}


suspend fun getNumbers() {
    flow {
        emit(1)
        emit(2)
    }.collect {
        println(it)
    }
}