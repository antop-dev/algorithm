package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P400Test {
    private val sut = P400()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        assertThat(sut.findNthDigit(3), `is`(3))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        assertThat(sut.findNthDigit(11), `is`(0))
    }

    // 최솟값 n = 1
    @Test
    fun `example 03`() {
        assertThat(sut.findNthDigit(1), `is`(1))
    }

    // 한 자리 수의 마지막
    @Test
    fun `example 04`() {
        assertThat(sut.findNthDigit(9), `is`(9))
    }

    // 10 의 첫 번째 자리
    @Test
    fun `example 05`() {
        assertThat(sut.findNthDigit(10), `is`(1))
    }

    // 11 의 첫 번째 자리
    @Test
    fun `example 06`() {
        assertThat(sut.findNthDigit(12), `is`(1))
    }

    // 11 의 두 번째 자리
    @Test
    fun `example 07`() {
        assertThat(sut.findNthDigit(13), `is`(1))
    }

    // 15 의 첫 번째 자리
    @Test
    fun `example 08`() {
        assertThat(sut.findNthDigit(20), `is`(1))
    }

    // 99 의 마지막 자리
    @Test
    fun `example 09`() {
        assertThat(sut.findNthDigit(189), `is`(9))
    }

    // 100 의 첫 번째 자리
    @Test
    fun `example 10`() {
        assertThat(sut.findNthDigit(190), `is`(1))
    }

    // 100 의 두 번째 자리
    @Test
    fun `example 11`() {
        assertThat(sut.findNthDigit(191), `is`(0))
    }

    // 100 의 세 번째 자리
    @Test
    fun `example 12`() {
        assertThat(sut.findNthDigit(192), `is`(0))
    }

    // 세 자리 수 중간
    @Test
    fun `example 13`() {
        assertThat(sut.findNthDigit(250), `is`(1))
    }

    // 세 자리 수 중간
    @Test
    fun `example 14`() {
        assertThat(sut.findNthDigit(365), `is`(5))
    }

    // 999 의 마지막 자리
    @Test
    fun `example 15`() {
        assertThat(sut.findNthDigit(2889), `is`(9))
    }

    // 1000 의 첫 번째 자리
    @Test
    fun `example 16`() {
        assertThat(sut.findNthDigit(2890), `is`(1))
    }

    // 1000 의 마지막 자리
    @Test
    fun `example 17`() {
        assertThat(sut.findNthDigit(2893), `is`(0))
    }

    // 네 자리 수 중간
    @Test
    fun `example 18`() {
        assertThat(sut.findNthDigit(5000), `is`(2))
    }

    // 네 자리 수 중간
    @Test
    fun `example 19`() {
        assertThat(sut.findNthDigit(9999), `is`(7))
    }

    // 9999 의 마지막 자리
    @Test
    fun `example 20`() {
        assertThat(sut.findNthDigit(38889), `is`(9))
    }

    // 10000 의 첫 번째 자리
    @Test
    fun `example 21`() {
        assertThat(sut.findNthDigit(38890), `is`(1))
    }

    // 다섯 자리 수 중간
    @Test
    fun `example 22`() {
        assertThat(sut.findNthDigit(100000), `is`(2))
    }

    // 여섯 자리 수
    @Test
    fun `example 23`() {
        assertThat(sut.findNthDigit(1000000), `is`(1))
    }

    // 일곱 자리 수
    @Test
    fun `example 24`() {
        assertThat(sut.findNthDigit(10000000), `is`(7))
    }

    // 여덟 자리 수
    @Test
    fun `example 25`() {
        assertThat(sut.findNthDigit(100000000), `is`(8))
    }

    // 99999999 의 마지막 자리
    @Test
    fun `example 26`() {
        assertThat(sut.findNthDigit(788888889), `is`(9))
    }

    // 100000000 의 첫 번째 자리
    @Test
    fun `example 27`() {
        assertThat(sut.findNthDigit(788888890), `is`(1))
    }

    // 아홉 자리 수
    @Test
    fun `example 28`() {
        assertThat(sut.findNthDigit(1000000000), `is`(1))
    }

    // 최댓값 직전
    @Test
    fun `example 29`() {
        assertThat(sut.findNthDigit(2147483646), `is`(2))
    }

    // 최댓값 n = 2^31 - 1
    @Test
    fun `example 30`() {
        assertThat(sut.findNthDigit(Int.MAX_VALUE), `is`(2))
    }
}
