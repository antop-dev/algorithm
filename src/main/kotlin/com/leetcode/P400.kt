package com.leetcode

// https://github.com/antop-dev/algorithm/issues/805
class P400 {
    fun findNthDigit(n: Int): Int {
        var num = n
        var d = 1
        var start = 1
        var count = 9
        // d * count 는 Int 범위를 넘을 수 있으므로 비교할 때만 Long 으로 계산
        while (num > d.toLong() * count) {
            num -= d * count // num 보다 작거나 같으므로 Int 범위 안
            d++
            start *= 10
            count *= 10
        }

        // d 구간에서 몇번째 숫자인가 (0-indexed)
        val i = (num - 1) / d
        // i번째 숫자는 몇인가
        var x = start + i
        // x몇 번째 자리 숫자 찾기 (왼쪽에서 k 번째, 0-indexed)
        val k = num - 1 - i * d
        repeat(d - 1 - k) { x /= 10 } // 오른쪽 자리들을 잘라냄
        return x % 10
    }
}
