package com.github.derminator.advent_of_code_2026.day1

fun main() {
    val bottom3 = Day1Common.frequencyOfIds.takeLast(3).map { it.key }
    println(bottom3.reduce { a, b -> a * b })
}