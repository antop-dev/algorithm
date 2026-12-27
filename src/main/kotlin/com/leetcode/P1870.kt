package com.leetcode

import kotlin.math.ceil

// https://github.com/antop-dev/algorithm/issues/810
class P1870 {
    fun minSpeedOnTime(dist: IntArray, hour: Double): Int {
        var min = 1
        var max = 100_000_000
        var ans = -1
        while (min <= max) {
            val speed = (min + max) / 2
            val time = time(dist, speed)
            if (time <= hour) {
                ans = speed
                max = speed - 1
            } else {
                min = speed + 1
            }
        }
        return ans
    }

    private fun time(dist: IntArray, speed: Int): Double {
        var time = 0.0
        for (i in 0 until dist.size - 1) {
            time += ceil(dist[i].toDouble() / speed.toDouble())
        }
        // 마지막은 정각을 맞추지 않아도 된다.
        time += dist.last().toDouble() / speed.toDouble()
        return time
    }
}
