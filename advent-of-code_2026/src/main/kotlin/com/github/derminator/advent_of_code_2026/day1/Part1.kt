package com.github.derminator.advent_of_code_2026.day1

fun main() {
    val top3 = Day1Common.frequencyOfIds.take(3).map { it.key }
    println(top3.reduce { a, b -> a * b })
}