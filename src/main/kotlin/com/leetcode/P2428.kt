package com.leetcode

// https://github.com/antop-dev/algorithm/issues/808
class P2428 {
    fun maxSum(grid: Array<IntArray>): Int {
        val n = grid.size + 1
        val m = grid[0].size + 1
        // 열 누적합
        val colSum = Array(n) { IntArray(m) }
        for (i in 1 until n) {
            for (j in 1 until m) {
                colSum[i][j] = colSum[i][j - 1] + grid[i - 1][j - 1]
            }
        }

        var ans = 0
        for (i in 1 until n - 2) {
            for (j in 1 until m - 2) {
                var sum = 0
                sum += colSum[i][j + 2] - colSum[i][j - 1]         // A B C
                sum += grid[i][j]                                  //   D
                sum += colSum[i + 2][j + 2] - colSum[i + 2][j - 1] // E F G
                ans = maxOf(ans, sum)
            }
        }
        return ans
    }
}
