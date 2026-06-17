package net.keno.worldgen.direction

import org.joml.Vector2i
import org.joml.Vector3i
import kotlin.experimental.and
import kotlin.experimental.or

class Direction(val byte: Byte) {

    companion object {
        const val NORTH: Byte = 0b100000
        const val SOUTH: Byte = 0b010000
        const val EAST: Byte = 0b001000
        const val WEST: Byte = 0b000100
        const val UP: Byte = 0b000010
        const val DOWN: Byte = 0b000001

        fun directionOfVec(x: Int, y: Int, z: Int): Direction {
            var dir = Direction(0b000000)
            // X axis
            if (x == 1) {
                dir = dir.addDirection(SOUTH)
            } else if (x == -1) {
                dir = dir.addDirection(NORTH)
            }
            // Y Axis
            if (y == 1) {
                dir = dir.addDirection(UP)
            } else if (y == -1) {
                dir = dir.addDirection(DOWN)
            }
            // Z axis
            if (z == 1) {
                dir = dir.addDirection(EAST)
            } else if (z == -1) {
                dir = dir.addDirection(WEST)
            }

            return dir
        }

        fun directionOfVec(vector: Vector3i): Direction {
            return directionOfVec(vector.x, vector.y, vector.z)
        }

        fun directionOfVec(vector: Vector2i): Direction {
            return directionOfVec(vector.x, 0, vector.y)
        }
    }

    fun getDirections(): String {
        val directions: StringBuilder = StringBuilder()

        if (byte and NORTH != 0.toByte()) {
            directions.append('N')
        }
        if (byte and SOUTH != 0.toByte()) {
            directions.append('S')
        }
        if (byte and EAST != 0.toByte()) {
            directions.append('E')
        }
        if (byte and WEST != 0.toByte()) {
            directions.append('W')
        }
        if (byte and UP != 0.toByte()) {
            directions.append('U')
        }
        if (byte and DOWN != 0.toByte()) {
            directions.append('D')
        }

        return directions.toString()
    }

    fun addDirection(directions: Byte): Direction {
        return Direction((this.byte or directions))
    }

    fun addDirection(directions: Direction): Direction {
        return addDirection(directions.byte)
    }

    fun rotateRight(shifts: Int): Direction = Direction(byte.rotateRight(shifts))

    fun rotateLeft(shifts: Int): Direction = Direction(byte.rotateLeft(shifts))
}