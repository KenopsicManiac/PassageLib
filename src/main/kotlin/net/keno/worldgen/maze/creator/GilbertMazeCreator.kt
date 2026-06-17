package net.keno.worldgen.maze.creator

import net.keno.utils.MathUtils
import net.keno.worldgen.maze.CellRegion
import net.minecraft.util.Identifier
import net.minecraft.util.math.ChunkPos
import net.minecraft.util.math.random.Random
import kotlin.math.abs
import kotlin.math.log2
import net.keno.utils.MathUtils.Companion.sgn
import net.keno.worldgen.direction.Direction
import net.keno.worldgen.maze.Cell
import org.joml.Vector2i
import kotlin.math.floor

@Suppress("DuplicatedCode")
class GilbertMazeCreator : AbstractMazeCreator {
    val width: Int
    val height: Int
    private var cellRegion: CellRegion
    private val indices: HashMap<Int, Vector2i> = hashMapOf()

    constructor(width: Int, height: Int, creatorId: Identifier) : super(creatorId) {
        if (width % 2 != 0 || height % 2 != 0) {
            throw IllegalArgumentException("width and height must be even, and multiples of 2")
        }

        if (MathUtils.isInteger(log2(width.toDouble()))) {
            throw IllegalArgumentException("width and height must be even, and multiples of 2")
        }

        this.width = width
        this.height = height
        this.cellRegion = CellRegion(width, height)
    }

    // Preparation formula derived from Jakub Červený's work
    override fun prepareCellRegion(
        chunkPos: ChunkPos,
        width: Int,
        height: Int,
        rand: Random
    ): CellRegion {
        cellRegion = createGilbertCurve(cellRegion)
        return cellRegion
    }

    // a recursively-called function that creates a gilbert-curve, and stores that data in a CellRegion object
    fun createGilbertCurve(region: CellRegion): CellRegion {
        if (width >= height) {
             generateGilbertCurve(0,0, width, 0, 0, height, region, 1)
        } else {
            generateGilbertCurve(0, 0, 0, height, width, 0, region, 1)
        }
        return cellRegion
    }

    fun generateGilbertCurve(x: Int, z: Int, ax: Int, ay: Int, bx: Int, by: Int, region: CellRegion, index: Int): Int {
        val w = abs(ax+ay)
        val h = abs(bx+by)
        var curIndex = index

        val da = Vector2i(sgn(ax), sgn(ay))
        val db = Vector2i(sgn(bx), sgn(by))

        if (h == 1) {
            if (w == 0) {
                region.addCell(composeGilbertCell(x, z,da,db))
                indices[curIndex] = Vector2i(x,z)
                return curIndex + 1
            }
            var clonedX = x
            var clonedZ = z
            for (i in 0..w) {
                region.addCell(composeGilbertCell(clonedX, clonedZ,da,db))
                indices[curIndex] = Vector2i(clonedX,clonedZ)
                clonedX += da.x
                clonedZ += da.y
                curIndex += 1
            }
            return curIndex
        }

        if (w == 1) {
            if (h == 0) {
                region.addCell(composeGilbertCell(x, z,da,db))
                indices[curIndex] = Vector2i(x,z)
                return curIndex + 1
            }
            var clonedX = x
            var clonedZ = z
            for (i in 0..h) {
                region.addCell(composeGilbertCell(clonedX, clonedZ,da,db))
                indices[curIndex] = Vector2i(clonedX,clonedZ)
                clonedX += db.x
                clonedZ += db.y
                curIndex += 1
            }
            return curIndex
        }

        var ax2: Int = floor(ax/2.0).toInt()
        var ay2: Int = floor(ay/2.0).toInt()
        var bx2: Int = floor(bx/2.0).toInt()
        var by2: Int = floor(by/2.0).toInt()

        val w2 = abs(ax2+ay2)
        val h2 = abs(bx2+by2)

        if (2*w > 3*h) {
            if (w2 % 2 != 0 && w > 2) {
                ax2 += da.x
                ay2 += da.y
            }

            // long case: split in two parts only
            curIndex = generateGilbertCurve(x, z, ax2, ay2, bx2, by2, region, curIndex)
            return generateGilbertCurve(x+ax2, z+ay2, ax-ax2, ay-ay2, bx, by, region, curIndex)
        } else {
            if (h2 % 2 != 0 && h > 2) {
                bx2 += db.x
                by2 += db.y
            }

            // standard case: one step up, one long horizontal, one step down
            curIndex = generateGilbertCurve(x, z, bx2, by2, ax2, ay2, region, curIndex)
            curIndex = generateGilbertCurve(x+bx2, z+by2, ax, ay, bx-bx2, by-by2, region, curIndex)
            return generateGilbertCurve(x+(ax-da.x)+(bx2-db.x), z+(ay-da.y)+(by2-db.y),
                -bx2, -by2, -(ax-ax2), -(ay-ay2), region, curIndex)
        }
    }

    fun composeGilbertCell(x: Int, z: Int, prevVec: Vector2i, nextVec: Vector2i): Cell {
        // Take into account that south is positive instead of north
        prevVec.y *= -1
        nextVec.y *= -1
        val d1 = Direction.directionOfVec(prevVec)
        val d2 = Direction.directionOfVec(nextVec)
        return Cell(x, 0, z, d1.addDirection(d2))
    }

    override fun processCellRegion(
        cellRegion: CellRegion,
        rand: Random
    ): CellRegion {
        return cellRegion
    }

    override fun cleanCellRegion(
        region: CellRegion,
        rand: Random
    ): CellRegion {
        return cellRegion
    }
}