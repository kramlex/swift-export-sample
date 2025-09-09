package com.github.jetbrains.modulea

class ClassFromA(private val name: String) {

    fun hello(): String {
        return "Hello from $name"
    }
}

fun moduleAFunction(): Int = 5

sealed interface SomeInterface<out T> {
    data object Loading : SomeInterface<Nothing>
    data class Loaded<T>(val data: T) : SomeInterface<T>
}

enum class SomeEnum {
    SOME_VALUE, SECOND_VALUE;
}

enum class SomeEnumWithAV(val value: Int) {
    SOME_VALUE(1),
    SECOND_VALUE(2);
}

suspend fun someAsyncFunc(int: Int): Int = 5