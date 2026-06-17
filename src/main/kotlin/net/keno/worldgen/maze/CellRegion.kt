package net.keno.worldgen.maze


import net.minecraft.util.math.BlockPos
import net.minecraft.util.math.ChunkPos

open class CellRegion(val width: Int, val height: Int) {
    val cells: MutableList<MutableList<Cell>> = mutableListOf()

    fun getWidth(): Int {
        return width
    }

    fun getHeight(): Int {
        return height
    }

    fun getCell(x: Int, z: Int): Cell {
        return cells[x][z]
    }

    fun getCell(pos: ChunkPos): Cell {
        return getCell(pos.x, pos.z)
    }

    fun getCell(pos: BlockPos): Cell {
        return getCell(pos.x, pos.z)
    }

    fun addCell(x: Int, z: Int, cell: Cell) {
        cells[x][z] = cell
    }

    fun addCell(cell: Cell) {
        cells[cell.x][cell.y] = cell
    }

    fun addCell(pos: ChunkPos, cell: Cell) {
        addCell(pos.x, pos.z, cell)
    }

    fun addCell(pos: BlockPos, cell: Cell) {
        addCell(pos.x, pos.z, cell)
    }
}