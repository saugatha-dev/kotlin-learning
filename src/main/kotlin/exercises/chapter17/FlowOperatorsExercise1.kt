package org.sau.exercises.chapter17

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

//fun main() = runBlocking {
//    getNumbers()
//        .filter {
//            it%2 == 0
//        }
//        .map {
//            it*10
//        }
//        .onEach {
//            println("Processed: $it")
//        }
//        .collect {
//            println("Final: $it")
//        }
//}



fun main() = runBlocking {
    getNumbers()
        .drop(3)
        .take(3)
        .collect {
            println("Final: $it")
        }
}

fun getNumbers() = flow {
    emit(1)
    emit(2)
    emit(3)
    emit(4)
    emit(5)
    emit(6)
    emit(7)
    emit(8)
    emit(9)
    emit(10)
}