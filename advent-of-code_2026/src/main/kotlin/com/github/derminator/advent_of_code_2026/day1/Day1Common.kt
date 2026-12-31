package com.github.derminator.advent_of_code_2026.day1

object Day1Common {
    private val input = this::class.java.getResourceAsStream("input.txt")?.use { it.readBytes().decodeToString() }
        ?: error("Cannot read input")

    val ids = input.lines().filter { it.isNotBlank() }.map { it.toInt() }
    val frequencyOfIds = ids.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }
}