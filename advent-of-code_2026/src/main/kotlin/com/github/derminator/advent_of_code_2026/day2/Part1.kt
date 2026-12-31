package com.github.derminator.advent_of_code_2026.day2

fun main() {
    val robot = RobotPosition()
    Day2Common.instructions.forEach { instruction ->
        robot.moveTo(Waypoint.valueOf(instruction.uppercase()))
    }
    println(robot.travelDistance)
}