package net.keno.worldgen.maze.creator

import net.keno.worldgen.maze.CellRegion
import net.minecraft.util.Identifier
import net.minecraft.util.math.ChunkPos
import net.minecraft.util.math.random.Random

abstract class AbstractMazeCreator(creatorId: Identifier) {
    fun createMaze(startPos: ChunkPos, width: Int, height: Int, rand: Random): CellRegion {
        val unprocessedRegion: CellRegion = prepareCellRegion(startPos, width, height, rand)
        val processedRegion = processCellRegion(unprocessedRegion, rand)
        return cleanCellRegion(processedRegion, rand)
    }

    /**Prepares the cell-region for processing*/
    abstract fun prepareCellRegion(chunkPos: ChunkPos, width: Int, height: Int, rand: Random): CellRegion

    /**Processes the cell region*/
    abstract fun processCellRegion(cellRegion: CellRegion, rand: Random): CellRegion

    /**Performs any necessary cleanup or tweaks to the region*/
    abstract fun cleanCellRegion(region: CellRegion, rand: Random): CellRegion
}