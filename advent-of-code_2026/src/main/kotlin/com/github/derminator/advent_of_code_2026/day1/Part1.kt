package com.github.derminator.advent_of_code_2026.day1

fun main() {
    val frequencyOfIds = Common.ids.groupingBy { it }.eachCount()
    val top3 = frequencyOfIds.entries.sortedByDescending { it.value }.take(3).map { it.key }
    println(top3.reduce { a, b -> a * b })
}