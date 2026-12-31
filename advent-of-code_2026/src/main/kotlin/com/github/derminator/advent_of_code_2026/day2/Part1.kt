package com.github.derminator.advent_of_code_2026.day2

enum class Waypoint {
    R,
    O,
    Y,
    G,
    B,
    V,
}

class RobotPosition {
    private var currentWaypoint: Waypoint = Waypoint.R
    var travelDistance: Int = 0
        private set

    fun moveTo(waypoint: Waypoint) {
        val rawDistance = waypoint.ordinal - currentWaypoint.ordinal
        val distance = if (rawDistance > 0) rawDistance else Waypoint.entries.size + rawDistance
        currentWaypoint = waypoint
        travelDistance += distance
    }
}

fun main() {
    val robot = RobotPosition()
    Day2Common.instructions.forEach { instruction ->
        robot.moveTo(Waypoint.valueOf(instruction.uppercase()))
    }
    println(robot.travelDistance)
}