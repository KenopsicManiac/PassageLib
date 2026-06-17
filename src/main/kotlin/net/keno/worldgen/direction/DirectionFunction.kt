package net.keno.worldgen.direction

fun interface DirectionFunction {
    fun getDirection(x: Int, y: Int, z: Int, width: Int, height: Int, index: Pair<Int, Int>): Direction
}