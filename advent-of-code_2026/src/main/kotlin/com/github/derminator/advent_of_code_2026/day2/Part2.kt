package com.github.derminator.advent_of_code_2026.day2

fun main() {
    val robot = RobotPosition()
    val remainingInstructions = Day2Common.instructions.toMutableList()
    while (remainingInstructions.isNotEmpty()) {
        val possibleMoves = remainingInstructions.toSet().map { Waypoint.valueOf(it.uppercase()) }
        val bestMove = possibleMoves.maxBy { robot.distanceTo(it) }
        robot.moveTo(bestMove)
        remainingInstructions.remove(bestMove.toString().lowercase().single())
    }
    println(robot.travelDistance)
}