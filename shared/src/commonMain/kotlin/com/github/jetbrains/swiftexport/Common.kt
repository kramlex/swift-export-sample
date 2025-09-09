package com.github.jetbrains.swiftexport

import com.github.jetbrains.modulea.ClassFromA
import com.github.jetbrains.modulea.SomeEnum
import com.github.jetbrains.modulea.SomeEnumWithAV
import com.github.jetbrains.modulea.SomeInterface
import com.github.jetbrains.moduleb.ClassFromB

class MyClass(val property: Int) {
    class Nested(val nestedProperty: Int)
}

typealias MyNested = MyClass.Nested

fun sum(a: MyClass, b: MyNested): Int =
    a.property + b.nestedProperty

fun useClassFromA(): ClassFromA {
    return ClassFromA("class_A")
}

fun useClassFromB(): ClassFromB {
    return ClassFromB("class_B")
}

fun sharedFunction(): Int = 15

fun String.repeated(times: Int): String {
    return "hello hello!"
}

val String.len: Int get() = length

fun overloaded(x: String) {}
fun overloaded(x: Int) {}
fun overloaded(x: Double) {}

fun loadingIntState(): SomeInterface<Int> = SomeInterface.Loading
fun loadedIntState(): SomeInterface<Int> = SomeInterface.Loaded(5)

fun se1(): SomeEnum = SomeEnum.SOME_VALUE
fun se2(): SomeEnum = SomeEnum.SECOND_VALUE

fun sewav1(): SomeEnumWithAV = SomeEnumWithAV.SOME_VALUE
fun sewav2(): SomeEnumWithAV = SomeEnumWithAV.SECOND_VALUE

fun kek(): Int = SomeEnumWithAV.SECOND_VALUE.value