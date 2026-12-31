package com.github.derminator.advent_of_code_2026.day2

object Day2Common {
    private val input = this::class.java.getResourceAsStream("input.txt")?.use { it.readBytes().decodeToString() }
        ?: error("Cannot read input")

    private val instructionLine = input.lines().single { it.isNotBlank() }

    val instructions = instructionLine.toCharArray()
}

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
        val distance = distanceTo(waypoint)
        currentWaypoint = waypoint
        travelDistance += distance
    }

    fun distanceTo(waypoint: Waypoint): Int {
        val rawDistance = waypoint.ordinal - currentWaypoint.ordinal
        return if (rawDistance > 0) rawDistance else Waypoint.entries.size + rawDistance
    }
}