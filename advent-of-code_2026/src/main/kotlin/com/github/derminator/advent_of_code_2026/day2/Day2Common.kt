package com.github.derminator.advent_of_code_2026.day2

object Day2Common {
    private val input = this::class.java.getResourceAsStream("input.txt")?.use { it.readBytes().decodeToString() }
        ?: error("Cannot read input")

    private val instructionLine = input.lines().single { it.isNotBlank() }

    val instructions = instructionLine.toCharArray()
}