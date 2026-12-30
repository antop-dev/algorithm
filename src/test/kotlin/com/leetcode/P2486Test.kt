package com.leetcode

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P2486Test {
    private val sut = P2486()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        assertThat(sut.appendCharacters("coaching", "coding"), `is`(4))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        assertThat(sut.appendCharacters("abcde", "a"), `is`(0))
    }

    // 문제 예제 3
    @Test
    fun `example 03`() {
        assertThat(sut.appendCharacters("z", "abcde"), `is`(5))
    }

    // 최소 길이 - 같은 문자
    @Test
    fun `example 04`() {
        assertThat(sut.appendCharacters("a", "a"), `is`(0))
    }

    // 최소 길이 - 다른 문자
    @Test
    fun `example 05`() {
        assertThat(sut.appendCharacters("a", "b"), `is`(1))
    }

    // s 와 t 가 같음
    @Test
    fun `example 06`() {
        assertThat(sut.appendCharacters("leetcode", "leetcode"), `is`(0))
    }

    // t 가 s 의 부분 수열
    @Test
    fun `example 07`() {
        assertThat(sut.appendCharacters("abcde", "ace"), `is`(0))
    }

    // t 의 앞부분만 매칭
    @Test
    fun `example 08`() {
        assertThat(sut.appendCharacters("abc", "abcdef"), `is`(3))
    }

    // t 가 s 보다 길고 전혀 매칭 안 됨
    @Test
    fun `example 09`() {
        assertThat(sut.appendCharacters("xyz", "abcdef"), `is`(6))
    }

    // 순서가 뒤집혀 있음
    @Test
    fun `example 10`() {
        assertThat(sut.appendCharacters("cba", "abc"), `is`(2))
    }

    // 중복 문자
    @Test
    fun `example 11`() {
        assertThat(sut.appendCharacters("aaaa", "aaaaaa"), `is`(2))
    }

    // 중복 문자 - 이미 포함
    @Test
    fun `example 12`() {
        assertThat(sut.appendCharacters("aaaaaa", "aaa"), `is`(0))
    }

    // t 의 첫 글자가 s 마지막에 있음
    @Test
    fun `example 13`() {
        assertThat(sut.appendCharacters("bcda", "abcd"), `is`(3))
    }

    // t 의 마지막 글자만 없음
    @Test
    fun `example 14`() {
        assertThat(sut.appendCharacters("abcdx", "abcde"), `is`(1))
    }

    // t 의 첫 글자만 있음
    @Test
    fun `example 15`() {
        assertThat(sut.appendCharacters("axxxx", "abcde"), `is`(4))
    }

    // 떨어져 있는 문자로 매칭
    @Test
    fun `example 16`() {
        assertThat(sut.appendCharacters("axbxcxd", "abcd"), `is`(0))
    }

    // 반복 패턴
    @Test
    fun `example 17`() {
        assertThat(sut.appendCharacters("ababab", "aaab"), `is`(0))
    }

    // 반복 패턴
    @Test
    fun `example 18`() {
        assertThat(sut.appendCharacters("ababab", "bbba"), `is`(1))
    }

    // 문자 하나 t 가 s 에 없음
    @Test
    fun `example 19`() {
        assertThat(sut.appendCharacters("abcdefg", "z"), `is`(1))
    }

    // 알파벳 전체
    @Test
    fun `example 20`() {
        assertThat(sut.appendCharacters("abcdefghijklmnopqrstuvwxyz", "zyx"), `is`(2))
    }

    // 알파벳 전체 포함
    @Test
    fun `example 21`() {
        assertThat(sut.appendCharacters("abcdefghijklmnopqrstuvwxyz", "abcdefghijklmnopqrstuvwxyz"), `is`(0))
    }

    // 부분 매칭 후 나머지
    @Test
    fun `example 22`() {
        assertThat(sut.appendCharacters("sequence", "sequential"), `is`(4))
    }

    // 앞부분 매칭
    @Test
    fun `example 23`() {
        assertThat(sut.appendCharacters("kotlin", "kotlinx"), `is`(1))
    }

    // 최대 길이 - 같은 문자열
    @Test
    fun `example 24`() {
        val s = "a".repeat(100000)
        val t = "a".repeat(100000)
        assertThat(sut.appendCharacters(s, t), `is`(0))
    }

    // 최대 길이 - 전혀 매칭 안 됨
    @Test
    fun `example 25`() {
        val s = "a".repeat(100000)
        val t = "b".repeat(100000)
        assertThat(sut.appendCharacters(s, t), `is`(100000))
    }

    // 최대 길이 s, 최소 길이 t
    @Test
    fun `example 26`() {
        val s = "ab".repeat(50000)
        val t = "b"
        assertThat(sut.appendCharacters(s, t), `is`(0))
    }

    // 최소 길이 s, 최대 길이 t
    @Test
    fun `example 27`() {
        val s = "z"
        val t = "z".repeat(100000)
        assertThat(sut.appendCharacters(s, t), `is`(99999))
    }

    // 최대 길이 - 절반만 매칭
    @Test
    fun `example 28`() {
        val s = "a".repeat(50000) + "b".repeat(50000)
        val t = "a".repeat(50000) + "c".repeat(50000)
        assertThat(sut.appendCharacters(s, t), `is`(50000))
    }

    // 최대 길이 - 반복 패턴
    @Test
    fun `example 29`() {
        val s = "ab".repeat(50000)
        val t = "ba".repeat(50000)
        assertThat(sut.appendCharacters(s, t), `is`(1))
    }

    // 최대 길이 - t 가 s 의 부분 수열
    @Test
    fun `example 30`() {
        val s = "abc".repeat(33333) + "a"
        val t = "c".repeat(33333)
        assertThat(sut.appendCharacters(s, t), `is`(0))
    }
}
