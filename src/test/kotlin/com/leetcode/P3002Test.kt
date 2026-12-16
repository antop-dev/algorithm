package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P3002Test {
    private val sut = P3002()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 1, 2), intArrayOf(1, 1, 1, 1)), `is`(2))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4, 5, 6), intArrayOf(2, 3, 2, 3, 2, 3)), `is`(5))
    }

    // 문제 예제 3
    @Test
    fun `example 03`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1, 2, 2, 3, 3), intArrayOf(4, 4, 5, 5, 6, 6)), `is`(6))
    }

    // 최소 길이(2) - 모두 같은 값
    @Test
    fun `example 04`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1), intArrayOf(1, 1)), `is`(1))
    }

    // 최소 길이(2) - 모두 다른 값
    @Test
    fun `example 05`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2), intArrayOf(3, 4)), `is`(2))
    }

    // 최소 길이(2) - 두 배열이 같음
    @Test
    fun `example 06`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2), intArrayOf(1, 2)), `is`(2))
    }

    // 최소 길이(2) - 순서만 다름
    @Test
    fun `example 07`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2), intArrayOf(2, 1)), `is`(2))
    }

    // 최소 길이(2) - 배열마다 한 종류
    @Test
    fun `example 08`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1), intArrayOf(2, 2)), `is`(2))
    }

    // 최소 길이(2) - 최대 값
    @Test
    fun `example 09`() {
        assertThat(sut.maximumSetSize(intArrayOf(1000000000, 1000000000), intArrayOf(1000000000, 1000000000)), `is`(1))
    }

    // 두 배열이 완전히 같음
    @Test
    fun `example 10`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4), intArrayOf(1, 2, 3, 4)), `is`(4))
    }

    // 공통 원소 없음
    @Test
    fun `example 11`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4), intArrayOf(5, 6, 7, 8)), `is`(4))
    }

    // 배열마다 한 종류 - 서로 다름
    @Test
    fun `example 12`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1, 1, 1), intArrayOf(2, 2, 2, 2)), `is`(2))
    }

    // 모두 같은 값
    @Test
    fun `example 13`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1, 1, 1), intArrayOf(1, 1, 1, 1)), `is`(1))
    }

    // nums2 는 nums1 의 부분 집합
    @Test
    fun `example 14`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4), intArrayOf(1, 1, 1, 1)), `is`(3))
    }

    // 중복이 있는 같은 배열
    @Test
    fun `example 15`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1, 2, 2), intArrayOf(1, 1, 2, 2)), `is`(2))
    }

    // 길이 6 - 두 배열이 같음
    @Test
    fun `example 16`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4, 5, 6), intArrayOf(1, 2, 3, 4, 5, 6)), `is`(6))
    }

    // 일부 공통 원소
    @Test
    fun `example 17`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4, 5, 6), intArrayOf(4, 5, 6, 7, 8, 9)), `is`(6))
    }

    // nums2 가 한 종류
    @Test
    fun `example 18`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4, 5, 6), intArrayOf(7, 7, 7, 7, 7, 7)), `is`(4))
    }

    // 배열마다 두 종류 - 서로 다름
    @Test
    fun `example 19`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 1, 1, 2, 2, 2), intArrayOf(3, 3, 3, 4, 4, 4)), `is`(4))
    }

    // 절반이 공통 원소
    @Test
    fun `example 20`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 4, 5, 6, 7, 8), intArrayOf(1, 2, 3, 4, 9, 10, 11, 12)), `is`(8))
    }

    // nums1 은 공통 원소만 존재
    @Test
    fun `example 21`() {
        assertThat(sut.maximumSetSize(intArrayOf(5, 5, 5, 5, 6, 6, 6, 6), intArrayOf(5, 6, 7, 8, 9, 10, 11, 12)), `is`(6))
    }

    // 반복되는 두 종류씩
    @Test
    fun `example 22`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 1, 2, 1, 2), intArrayOf(3, 4, 3, 4, 3, 4)), `is`(4))
    }

    // 중복이 있는 같은 배열 (세 종류)
    @Test
    fun `example 23`() {
        assertThat(sut.maximumSetSize(intArrayOf(1, 2, 3, 1, 2, 3), intArrayOf(1, 2, 3, 1, 2, 3)), `is`(3))
    }

    // 공통 원소 두 개
    @Test
    fun `example 24`() {
        assertThat(sut.maximumSetSize(intArrayOf(10, 20, 30, 40), intArrayOf(30, 40, 50, 60)), `is`(4))
    }

    // 최대 길이 - 모두 같은 값
    @Test
    fun `example 25`() {
        val nums1 = IntArray(20000) { 1 }
        val nums2 = IntArray(20000) { 1 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(1))
    }

    // 최대 길이 - 공통 원소 없음
    @Test
    fun `example 26`() {
        val nums1 = IntArray(20000) { it + 1 }
        val nums2 = IntArray(20000) { it + 20001 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(20000))
    }

    // 최대 길이 - 두 배열이 같음
    @Test
    fun `example 27`() {
        val nums1 = IntArray(20000) { it + 1 }
        val nums2 = IntArray(20000) { it + 1 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(20000))
    }

    // 최대 길이 - nums2 가 한 종류
    @Test
    fun `example 28`() {
        val nums1 = IntArray(20000) { it + 1 }
        val nums2 = IntArray(20000) { 1 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(10001))
    }

    // 최대 길이 - 절반이 공통 원소
    @Test
    fun `example 29`() {
        val nums1 = IntArray(20000) { it + 1 }
        val nums2 = IntArray(20000) { it + 10001 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(20000))
    }

    // 최대 길이 - nums1 이 최대 값 한 종류
    @Test
    fun `example 30`() {
        val nums1 = IntArray(20000) { 1000000000 }
        val nums2 = IntArray(20000) { it + 1 }
        assertThat(sut.maximumSetSize(nums1, nums2), `is`(10001))
    }
}
