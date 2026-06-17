package net.keno.utils

import kotlin.math.floor

class MathUtils {
    companion object {
        fun isInteger(input: Double): Boolean {
            sgn(1)
            return (input == floor(input)) && !input.isInfinite()
        }

        fun sgn(x: Int): Int {
            if (x < 0) {
                return -1
            }
            if (x > 0) {
                return 1
            }
            return 0
        }
    }
}