package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P2472Test {
    private val sut = P2472()

    @Test
    fun `example 01`() {
        val s = "abaccdbbd"
        val k = 3
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 02`() {
        val s = "adbcda"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(0))
    }

    // s.length, k가 최소(1)인 경우
    @Test
    fun `example 03`() {
        val s = "a"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 04`() {
        val s = "aa"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 05`() {
        val s = "aa"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 06`() {
        val s = "aaa"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(3))
    }

    @Test
    fun `example 07`() {
        val s = "aaa"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 08`() {
        val s = "aaaa"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 09`() {
        val s = "abcba"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(5))
    }

    @Test
    fun `example 10`() {
        val s = "abcba"
        val k = 5
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 11`() {
        val s = "aaaaa"
        val k = 3
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 12`() {
        val s = "aaaaaa"
        val k = 3
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 13`() {
        val s = "racecar"
        val k = 7
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 14`() {
        val s = "racecarracecar"
        val k = 7
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 15`() {
        val s = "ab"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    // 유효한 팰린드롬 부분 문자열이 없는 경우
    @Test
    fun `example 16`() {
        val s = "ab"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(0))
    }

    @Test
    fun `example 17`() {
        val s = "ba"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 18`() {
        val s = "zzz"
        val k = 3
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 19`() {
        val s = "zzzz"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(4))
    }

    @Test
    fun `example 20`() {
        val s = "zzzz"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 21`() {
        val s = "zzzzzz"
        val k = 3
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    // 팰린드롬이 될 수 없는 문자열인 경우
    @Test
    fun `example 22`() {
        val s = "abcdefgh"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(0))
    }

    @Test
    fun `example 23`() {
        val s = "aabb"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    @Test
    fun `example 24`() {
        val s = "abba"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 25`() {
        val s = "abba"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(4))
    }

    @Test
    fun `example 26`() {
        val s = "aabbaa"
        val k = 2
        assertThat(sut.maxPalindromes(s, k), `is`(3))
    }

    @Test
    fun `example 27`() {
        val s = "aabbaa"
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(6))
    }

    @Test
    fun `example 28`() {
        val s = "xyzzyx"
        val k = 6
        assertThat(sut.maxPalindromes(s, k), `is`(1))
    }

    @Test
    fun `example 29`() {
        val s = "xyzzyxxyzzyx"
        val k = 6
        assertThat(sut.maxPalindromes(s, k), `is`(2))
    }

    // s.length가 최대(2,000)인 경우
    @Test
    fun `example 30`() {
        val s = "a".repeat(2000)
        val k = 1
        assertThat(sut.maxPalindromes(s, k), `is`(2000))
    }
}
