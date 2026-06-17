package net.keno.worldgen.maze

fun interface IndexFunction {
    fun index(x: Int, y: Int, z: Int, width: Int, height: Int): Pair<Int, Int>
}