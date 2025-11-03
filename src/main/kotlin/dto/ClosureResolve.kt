package com.jv1ctor.dto

data class ClosureResolve(
    val rows: Int,
    val columns: Int,
    val arr: FloatArray
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as ClosureResolve

        if (rows != other.rows) return false
        if (columns != other.columns) return false
        if (!arr.contentEquals(other.arr)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = rows
        result = 31 * result + columns
        result = 31 * result + arr.contentHashCode()
        return result
    }
}
