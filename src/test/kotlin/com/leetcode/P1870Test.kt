package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P1870Test {
    private val sut = P1870()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 3, 2), 6.0), `is`(1))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 3, 2), 2.7), `is`(3))
    }

    // 문제 예제 3
    @Test
    fun `example 03`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 3, 2), 1.9), `is`(-1))
    }

    // 최소 길이(1) - 시간이 넉넉함
    @Test
    fun `example 04`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1), 1.0), `is`(1))
    }

    // 최소 길이(1) - 가장 짧은 시간
    @Test
    fun `example 05`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1), 0.01), `is`(100))
    }

    // 최소 길이(1) - 최대 거리, 가장 짧은 시간
    @Test
    fun `example 06`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(100000), 0.01), `is`(10000000))
    }

    // 최소 길이(1) - 최대 거리, 가장 긴 시간
    @Test
    fun `example 07`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(100000), 1000000000.0), `is`(1))
    }

    // 마지막 구간만 빠르게 가야 함
    @Test
    fun `example 08`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 1, 100000), 2.01), `is`(10000000))
    }

    // 정수 시간으로는 마지막 구간을 갈 수 없음
    @Test
    fun `example 09`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 1), 1.0), `is`(-1))
    }

    // 마지막 구간에 0.01 시간만 남음
    @Test
    fun `example 10`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 1), 1.01), `is`(100))
    }

    // 섞인 거리
    @Test
    fun `example 11`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(5, 3, 4, 6, 2, 2, 7), 10.92), `is`(4))
    }

    // 시간이 넉넉해서 속도 1
    @Test
    fun `example 12`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(2, 1, 5, 4, 4, 3, 2, 9, 2, 10), 75.12), `is`(1))
    }

    // 시간이 구간 수와 같음
    @Test
    fun `example 13`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 2, 3, 4, 5), 5.0), `is`(5))
    }

    // 시간이 구간 수보다 조금 적음
    @Test
    fun `example 14`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 2, 3, 4, 5), 4.99), `is`(6))
    }

    // 모두 같은 거리
    @Test
    fun `example 15`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(10, 10, 10), 3.0), `is`(10))
    }

    // 모두 같은 거리 - 여유 시간
    @Test
    fun `example 16`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(10, 10, 10), 3.5), `is`(10))
    }

    // 한 구간 - 소수 시간
    @Test
    fun `example 17`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(7), 2.5), `is`(3))
    }

    // 시간이 구간 수 - 1 보다 작거나 같음
    @Test
    fun `example 18`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 1, 1, 1), 3.0), `is`(-1))
    }

    // 대기 시간이 생김
    @Test
    fun `example 19`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(3, 3, 3), 7.5), `is`(2))
    }

    // 최대 거리 두 구간
    @Test
    fun `example 20`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(100000, 100000), 2.0), `is`(100000))
    }

    // 마지막 구간이 최대 거리
    @Test
    fun `example 21`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 100000), 1.5), `is`(200000))
    }

    // 구간 수 - 1 과 같은 정수 시간
    @Test
    fun `example 22`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(1, 1, 1), 2.0), `is`(-1))
    }

    // 마지막 구간 0.01 시간
    @Test
    fun `example 23`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(2, 2, 2), 2.01), `is`(200))
    }

    // 한 구간 - 0.5 시간
    @Test
    fun `example 24`() {
        assertThat(sut.minSpeedOnTime(intArrayOf(9), 0.5), `is`(18))
    }

    // 최대 길이 - 모두 1, 시간이 구간 수와 같음
    @Test
    fun `example 25`() {
        val dist = IntArray(100000) { 1 }
        assertThat(sut.minSpeedOnTime(dist, 100000.0), `is`(1))
    }

    // 최대 길이 - 모두 1, 마지막 구간 0.01 시간
    @Test
    fun `example 26`() {
        val dist = IntArray(100000) { 1 }
        assertThat(sut.minSpeedOnTime(dist, 99999.01), `is`(100))
    }

    // 최대 길이 - 시간이 부족해서 도착 불가
    @Test
    fun `example 27`() {
        val dist = IntArray(100000) { 1 }
        assertThat(sut.minSpeedOnTime(dist, 99998.99), `is`(-1))
    }

    // 최대 길이 - 모두 최대 거리, 가장 긴 시간
    @Test
    fun `example 28`() {
        val dist = IntArray(100000) { 100000 }
        assertThat(sut.minSpeedOnTime(dist, 1000000000.0), `is`(10))
    }

    // 최대 길이 - 모두 최대 거리, 마지막 구간 0.5 시간
    @Test
    fun `example 29`() {
        val dist = IntArray(100000) { 100000 }
        assertThat(sut.minSpeedOnTime(dist, 99999.5), `is`(200000))
    }

    // 최대 길이 - 증가하는 거리, 가장 긴 시간
    @Test
    fun `example 30`() {
        val dist = IntArray(100000) { it + 1 }
        assertThat(sut.minSpeedOnTime(dist, 1000000000.0), `is`(6))
    }
}
