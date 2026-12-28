package com.leetcode

import com.leetcode.P725.ListNode
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P725Test {
    private val sut = P725()

    // 문제 예제 1
    @Test
    fun `example 01`() {
        val head = listOf(1, 2, 3).toListNode()
        val actual = sut.splitListToParts(head, 5).map { it.toList() }
        val expected = listOf(listOf(1), listOf(2), listOf(3), listOf(), listOf())
        assertThat(actual, `is`(expected))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        val head = (1..10).toList().toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        val expected = listOf(listOf(1, 2, 3, 4), listOf(5, 6, 7), listOf(8, 9, 10))
        assertThat(actual, `is`(expected))
    }

    // 빈 리스트, 최소 k
    @Test
    fun `example 03`() {
        val actual = sut.splitListToParts(null, 1).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf())))
    }

    // 빈 리스트, 최대 k
    @Test
    fun `example 04`() {
        val actual = sut.splitListToParts(null, 50).map { it.toList() }
        assertThat(actual, `is`(List(50) { listOf() }))
    }

    // 노드 1개, 최소 k
    @Test
    fun `example 05`() {
        val head = listOf(1).toListNode()
        val actual = sut.splitListToParts(head, 1).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1))))
    }

    // 노드 1개, 최대 k
    @Test
    fun `example 06`() {
        val head = listOf(1).toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        val expected = listOf(listOf(1)) + List(49) { listOf() }
        assertThat(actual, `is`(expected))
    }

    // k = 1 이면 전체 그대로
    @Test
    fun `example 07`() {
        val head = listOf(1, 2).toListNode()
        val actual = sut.splitListToParts(head, 1).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2))))
    }

    // 노드 수 == k
    @Test
    fun `example 08`() {
        val head = listOf(1, 2).toListNode()
        val actual = sut.splitListToParts(head, 2).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1), listOf(2))))
    }

    // 나누어 떨어짐
    @Test
    fun `example 09`() {
        val head = listOf(1, 2, 3, 4).toListNode()
        val actual = sut.splitListToParts(head, 2).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2), listOf(3, 4))))
    }

    // 나머지 1 - 앞 파트가 더 김
    @Test
    fun `example 10`() {
        val head = listOf(1, 2, 3, 4, 5).toListNode()
        val actual = sut.splitListToParts(head, 2).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2, 3), listOf(4, 5))))
    }

    // 나머지 1
    @Test
    fun `example 11`() {
        val head = (1..7).toList().toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2, 3), listOf(4, 5), listOf(6, 7))))
    }

    // 노드 수 == k (5개)
    @Test
    fun `example 12`() {
        val head = (1..5).toList().toListNode()
        val actual = sut.splitListToParts(head, 5).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1), listOf(2), listOf(3), listOf(4), listOf(5))))
    }

    // 나머지 2
    @Test
    fun `example 13`() {
        val head = (1..6).toList().toListNode()
        val actual = sut.splitListToParts(head, 4).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2), listOf(3, 4), listOf(5), listOf(6))))
    }

    // 나머지 2 (11개를 3개로)
    @Test
    fun `example 14`() {
        val head = (1..11).toList().toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        val expected = listOf(listOf(1, 2, 3, 4), listOf(5, 6, 7, 8), listOf(9, 10, 11))
        assertThat(actual, `is`(expected))
    }

    // 최소 값(0)만 존재
    @Test
    fun `example 15`() {
        val head = listOf(0, 0, 0).toListNode()
        val actual = sut.splitListToParts(head, 2).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(0, 0), listOf(0))))
    }

    // 최대 값(1000)만 존재, 노드 수 < k
    @Test
    fun `example 16`() {
        val head = listOf(1000, 1000).toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1000), listOf(1000), listOf())))
    }

    // 나머지 2 (8개를 3개로)
    @Test
    fun `example 17`() {
        val head = (1..8).toList().toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2, 3), listOf(4, 5, 6), listOf(7, 8))))
    }

    // 나머지 1 (9개를 4개로)
    @Test
    fun `example 18`() {
        val head = (1..9).toList().toListNode()
        val actual = sut.splitListToParts(head, 4).map { it.toList() }
        val expected = listOf(listOf(1, 2, 3), listOf(4, 5), listOf(6, 7), listOf(8, 9))
        assertThat(actual, `is`(expected))
    }

    // 내림차순 값 - 순서 유지
    @Test
    fun `example 19`() {
        val head = listOf(5, 4, 3, 2, 1).toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(5, 4), listOf(3, 2), listOf(1))))
    }

    // 노드 수 == k (10개)
    @Test
    fun `example 20`() {
        val head = (1..10).toList().toListNode()
        val actual = sut.splitListToParts(head, 10).map { it.toList() }
        assertThat(actual, `is`((1..10).map { listOf(it) }))
    }

    // 노드 수 + 1 == k
    @Test
    fun `example 21`() {
        val head = (1..10).toList().toListNode()
        val actual = sut.splitListToParts(head, 11).map { it.toList() }
        assertThat(actual, `is`((1..10).map { listOf(it) } + listOf(listOf())))
    }

    // k = 1 (10개)
    @Test
    fun `example 22`() {
        val head = (1..10).toList().toListNode()
        val actual = sut.splitListToParts(head, 1).map { it.toList() }
        assertThat(actual, `is`(listOf((1..10).toList())))
    }

    // 49개를 최대 k 로
    @Test
    fun `example 23`() {
        val head = (1..49).toList().toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        assertThat(actual, `is`((1..49).map { listOf(it) } + listOf(listOf())))
    }

    // 50개를 최대 k 로
    @Test
    fun `example 24`() {
        val head = (1..50).toList().toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        assertThat(actual, `is`((1..50).map { listOf(it) }))
    }

    // 51개를 최대 k 로 - 첫 파트만 2개
    @Test
    fun `example 25`() {
        val head = (1..51).toList().toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        assertThat(actual, `is`(listOf(listOf(1, 2)) + (3..51).map { listOf(it) }))
    }

    // 최대 노드 수, 최소 k
    @Test
    fun `example 26`() {
        val head = (1..1000).toList().toListNode()
        val actual = sut.splitListToParts(head, 1).map { it.toList() }
        assertThat(actual, `is`(listOf((1..1000).toList())))
    }

    // 최대 노드 수, 최대 k - 20개씩
    @Test
    fun `example 27`() {
        val head = (1..1000).toList().toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        assertThat(actual, `is`((1..1000).toList().chunked(20)))
    }

    // 최대 노드 수, k = 3
    @Test
    fun `example 28`() {
        val head = (1..1000).toList().toListNode()
        val actual = sut.splitListToParts(head, 3).map { it.toList() }
        val expected = listOf((1..334).toList(), (335..667).toList(), (668..1000).toList())
        assertThat(actual, `is`(expected))
    }

    // 최대 노드 수, k = 7 - 나머지 6
    @Test
    fun `example 29`() {
        val head = (1..1000).toList().toListNode()
        val actual = sut.splitListToParts(head, 7).map { it.toList() }
        val expected = listOf(
            (1..143).toList(),
            (144..286).toList(),
            (287..429).toList(),
            (430..572).toList(),
            (573..715).toList(),
            (716..858).toList(),
            (859..1000).toList(),
        )
        assertThat(actual, `is`(expected))
    }

    // 최대 노드 수, 모두 최대 값, 최대 k
    @Test
    fun `example 30`() {
        val head = List(1000) { 1000 }.toListNode()
        val actual = sut.splitListToParts(head, 50).map { it.toList() }
        assertThat(actual, `is`(List(50) { List(20) { 1000 } }))
    }

    private fun List<Int>.toListNode(): ListNode? {
        val dummy = ListNode(0)
        var curr = dummy
        for (v in this) {
            curr.next = ListNode(v)
            curr = curr.next!!
        }
        return dummy.next
    }

    private fun ListNode?.toList(): List<Int> {
        val result = mutableListOf<Int>()
        var node = this
        while (node != null) {
            result.add(node.`val`)
            node = node.next
        }
        return result
    }
}
