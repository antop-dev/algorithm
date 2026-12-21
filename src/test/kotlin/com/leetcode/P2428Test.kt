package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P2428Test {
    private val sut = P2428()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        val grid = arrayOf(
            intArrayOf(6, 2, 1, 3),
            intArrayOf(4, 2, 1, 5),
            intArrayOf(9, 2, 8, 7),
            intArrayOf(4, 1, 2, 9),
        )
        assertThat(sut.maxSum(grid), `is`(30))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9),
        )
        assertThat(sut.maxSum(grid), `is`(35))
    }

    // 최소 크기(3x3) - 모두 1
    @Test
    fun `example 03`() {
        val grid = arrayOf(
            intArrayOf(1, 1, 1),
            intArrayOf(1, 1, 1),
            intArrayOf(1, 1, 1),
        )
        assertThat(sut.maxSum(grid), `is`(7))
    }

    // 최소 크기(3x3) - 모두 0
    @Test
    fun `example 04`() {
        val grid = arrayOf(
            intArrayOf(0, 0, 0),
            intArrayOf(0, 0, 0),
            intArrayOf(0, 0, 0),
        )
        assertThat(sut.maxSum(grid), `is`(0))
    }

    // 최소 크기(3x3) - 모두 최대 값
    @Test
    fun `example 05`() {
        val grid = arrayOf(
            intArrayOf(1000000, 1000000, 1000000),
            intArrayOf(1000000, 1000000, 1000000),
            intArrayOf(1000000, 1000000, 1000000),
        )
        assertThat(sut.maxSum(grid), `is`(7000000))
    }

    // 가운데 값이 큼
    @Test
    fun `example 06`() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(0, 100, 0),
            intArrayOf(4, 5, 6),
        )
        assertThat(sut.maxSum(grid), `is`(121))
    }

    // 모서리 값만 존재
    @Test
    fun `example 07`() {
        val grid = arrayOf(
            intArrayOf(100, 0, 100),
            intArrayOf(0, 0, 0),
            intArrayOf(100, 0, 100),
        )
        assertThat(sut.maxSum(grid), `is`(400))
    }

    // 모래시계에 포함되지 않는 칸에만 값이 존재
    @Test
    fun `example 08`() {
        val grid = arrayOf(
            intArrayOf(0, 100, 0),
            intArrayOf(100, 0, 100),
            intArrayOf(0, 100, 0),
        )
        assertThat(sut.maxSum(grid), `is`(200))
    }

    // 3x4 - 가로로 긴 격자
    @Test
    fun `example 09`() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(5, 6, 7, 8),
            intArrayOf(9, 10, 11, 12),
        )
        assertThat(sut.maxSum(grid), `is`(49))
    }

    // 4x3 - 세로로 긴 격자
    @Test
    fun `example 10`() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9),
            intArrayOf(10, 11, 12),
        )
        assertThat(sut.maxSum(grid), `is`(56))
    }

    // 왼쪽 끝 모래시계가 최대
    @Test
    fun `example 11`() {
        val grid = arrayOf(
            intArrayOf(9, 9, 9, 0, 0),
            intArrayOf(0, 9, 0, 0, 0),
            intArrayOf(9, 9, 9, 0, 0),
        )
        assertThat(sut.maxSum(grid), `is`(63))
    }

    // 오른쪽 끝 모래시계가 최대
    @Test
    fun `example 12`() {
        val grid = arrayOf(
            intArrayOf(0, 0, 1, 1, 1),
            intArrayOf(0, 0, 0, 1, 0),
            intArrayOf(0, 0, 1, 1, 1),
        )
        assertThat(sut.maxSum(grid), `is`(7))
    }

    // 체크 무늬
    @Test
    fun `example 13`() {
        val grid = arrayOf(
            intArrayOf(5, 1, 5, 1),
            intArrayOf(1, 9, 1, 9),
            intArrayOf(5, 1, 5, 1),
            intArrayOf(1, 9, 1, 9),
        )
        assertThat(sut.maxSum(grid), `is`(43))
    }

    // 4x5 섞인 값
    @Test
    fun `example 14`() {
        val grid = arrayOf(
            intArrayOf(3, 7, 2, 8, 1),
            intArrayOf(6, 4, 9, 5, 0),
            intArrayOf(2, 8, 1, 7, 3),
            intArrayOf(9, 5, 0, 6, 4),
        )
        assertThat(sut.maxSum(grid), `is`(42))
    }

    // 가운데만 최대 값
    @Test
    fun `example 15`() {
        val grid = arrayOf(
            intArrayOf(1, 1, 1),
            intArrayOf(1, 1000000, 1),
            intArrayOf(1, 1, 1),
        )
        assertThat(sut.maxSum(grid), `is`(1000006))
    }

    // 윗줄과 아랫줄만 최대 값
    @Test
    fun `example 16`() {
        val grid = arrayOf(
            intArrayOf(1000000, 1000000, 1000000),
            intArrayOf(0, 0, 0),
            intArrayOf(1000000, 1000000, 1000000),
        )
        assertThat(sut.maxSum(grid), `is`(6000000))
    }

    // 4x4 증가하는 값
    @Test
    fun `example 17`() {
        val grid = arrayOf(
            intArrayOf(0, 1, 2, 3),
            intArrayOf(4, 5, 6, 7),
            intArrayOf(8, 9, 10, 11),
            intArrayOf(12, 13, 14, 15),
        )
        assertThat(sut.maxSum(grid), `is`(70))
    }

    // 5x5 섞인 값
    @Test
    fun `example 18`() {
        val grid = arrayOf(
            intArrayOf(0, 3, 6, 9, 2),
            intArrayOf(7, 0, 3, 6, 9),
            intArrayOf(4, 7, 0, 3, 6),
            intArrayOf(1, 4, 7, 0, 3),
            intArrayOf(8, 1, 4, 7, 0),
        )
        assertThat(sut.maxSum(grid), `is`(32))
    }

    // 아래쪽 모래시계가 최대
    @Test
    fun `example 19`() {
        val grid = arrayOf(
            intArrayOf(0, 0, 0),
            intArrayOf(0, 0, 0),
            intArrayOf(1, 1, 1),
            intArrayOf(0, 1, 0),
            intArrayOf(1, 1, 1),
        )
        assertThat(sut.maxSum(grid), `is`(7))
    }

    // 위쪽 모래시계가 최대
    @Test
    fun `example 20`() {
        val grid = arrayOf(
            intArrayOf(2, 2, 2),
            intArrayOf(0, 2, 0),
            intArrayOf(2, 2, 2),
            intArrayOf(0, 0, 0),
            intArrayOf(1, 1, 1),
        )
        assertThat(sut.maxSum(grid), `is`(14))
    }

    // 가운데 줄 값은 모래시계에 하나만 포함
    @Test
    fun `example 21`() {
        val grid = arrayOf(
            intArrayOf(0, 0, 0, 0),
            intArrayOf(50, 50, 50, 50),
            intArrayOf(0, 0, 0, 0),
        )
        assertThat(sut.maxSum(grid), `is`(50))
    }

    // 대각선 값
    @Test
    fun `example 22`() {
        val grid = arrayOf(
            intArrayOf(1, 0, 0, 0),
            intArrayOf(0, 1, 0, 0),
            intArrayOf(0, 0, 1, 0),
            intArrayOf(0, 0, 0, 1),
        )
        assertThat(sut.maxSum(grid), `is`(3))
    }

    // 모래시계 두 개가 겹침
    @Test
    fun `example 23`() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3, 2, 1),
            intArrayOf(0, 9, 0, 9, 0),
            intArrayOf(1, 2, 3, 2, 1),
        )
        assertThat(sut.maxSum(grid), `is`(21))
    }

    // 최대 크기(3x150) - 열 번호
    @Test
    fun `example 24`() {
        val grid = Array(3) { IntArray(150) { c -> c } }
        assertThat(sut.maxSum(grid), `is`(1036))
    }

    // 최대 크기(150x3) - 행 번호
    @Test
    fun `example 25`() {
        val grid = Array(150) { r -> IntArray(3) { r } }
        assertThat(sut.maxSum(grid), `is`(1036))
    }

    // 최대 크기(150x150) - 모두 0
    @Test
    fun `example 26`() {
        val grid = Array(150) { IntArray(150) }
        assertThat(sut.maxSum(grid), `is`(0))
    }

    // 최대 크기(150x150) - 모두 최대 값
    @Test
    fun `example 27`() {
        val grid = Array(150) { IntArray(150) { 1000000 } }
        assertThat(sut.maxSum(grid), `is`(7000000))
    }

    // 최대 크기(150x150) - 행 + 열
    @Test
    fun `example 28`() {
        val grid = Array(150) { r -> IntArray(150) { c -> r + c } }
        assertThat(sut.maxSum(grid), `is`(2072))
    }

    // 최대 크기(150x150) - 반복되는 값
    @Test
    fun `example 29`() {
        val grid = Array(150) { r -> IntArray(150) { c -> (r * 150 + c) % 1000 } }
        assertThat(sut.maxSum(grid), `is`(5936))
    }

    // 최대 크기(150x150) - 한 칸만 최대 값
    @Test
    fun `example 30`() {
        val grid = Array(150) { r -> IntArray(150) { c -> if (r == 75 && c == 75) 1000000 else 0 } }
        assertThat(sut.maxSum(grid), `is`(1000000))
    }

    @Test
    fun `example 31`() {
        val grid = arrayOf(
            intArrayOf(520626, 685427, 788912, 800638, 717251, 683428),
            intArrayOf(23602, 608915, 697585, 957500, 154778, 209236),
            intArrayOf(287585, 588801, 818234, 73530, 939116, 252369),
        )
        assertThat(sut.maxSum(grid), `is`(5095181))
    }
}
