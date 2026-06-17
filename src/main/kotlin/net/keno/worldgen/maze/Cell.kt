package net.keno.worldgen.maze

import net.keno.worldgen.direction.Direction

data class Cell(val x: Int, val y: Int, val z: Int, var dir: Direction)
