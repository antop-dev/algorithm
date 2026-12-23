package com.leetcode

import com.leetcode.P701.TreeNode
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.jupiter.api.Test

class P701Test {
    private val sut = P701()

    // LeetCode 레벨 순회 표현([1,2,null,3])으로 트리 생성
    private fun treeOf(values: List<Int?>): TreeNode? {
        if (values.isEmpty() || values[0] == null) return null
        val root = TreeNode(values[0]!!)
        val queue = ArrayDeque(listOf(root))
        var i = 1
        while (queue.isNotEmpty() && i < values.size) {
            val node = queue.removeFirst()
            values[i++]?.let { node.left = TreeNode(it).also(queue::add) }
            if (i < values.size) {
                values[i++]?.let { node.right = TreeNode(it).also(queue::add) }
            }
        }
        return root
    }

    // 트리를 LeetCode 레벨 순회 표현으로 변환 (끝의 null 은 제거)
    private fun toList(root: TreeNode?): List<Int?> {
        val result = mutableListOf<Int?>()
        val queue = ArrayDeque<TreeNode?>()
        queue.add(root)
        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            result += node?.`val`
            if (node != null) {
                queue.add(node.left)
                queue.add(node.right)
            }
        }
        while (result.isNotEmpty() && result.last() == null) result.removeLast()
        return result
    }

    // 문제 예제 1
    @Test
    fun `example 01`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 5)), `is`(listOf(4, 2, 7, 1, 3, 5)))
    }

    // 문제 예제 2
    @Test
    fun `example 02`() {
        val root = treeOf(listOf(40, 20, 60, 10, 30, 50, 70))
        assertThat(toList(sut.insertIntoBST(root, 25)), `is`(listOf(40, 20, 60, 10, 30, 50, 70, null, null, 25)))
    }

    // 문제 예제 3
    @Test
    fun `example 03`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3, null, null, null, null, null, null))
        assertThat(toList(sut.insertIntoBST(root, 5)), `is`(listOf(4, 2, 7, 1, 3, 5)))
    }

    // 빈 트리
    @Test
    fun `example 04`() {
        val root = treeOf(emptyList())
        assertThat(toList(sut.insertIntoBST(root, 5)), `is`(listOf(5)))
    }

    // 노드 1개 - 왼쪽에 삽입
    @Test
    fun `example 05`() {
        val root = treeOf(listOf(1))
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(listOf(1, 0)))
    }

    // 노드 1개 - 오른쪽에 삽입
    @Test
    fun `example 06`() {
        val root = treeOf(listOf(1))
        assertThat(toList(sut.insertIntoBST(root, 2)), `is`(listOf(1, null, 2)))
    }

    // 최소 값 트리에 최대 값 삽입
    @Test
    fun `example 07`() {
        val root = treeOf(listOf(-100000000))
        assertThat(toList(sut.insertIntoBST(root, 100000000)), `is`(listOf(-100000000, null, 100000000)))
    }

    // 최대 값 트리에 최소 값 삽입
    @Test
    fun `example 08`() {
        val root = treeOf(listOf(100000000))
        assertThat(toList(sut.insertIntoBST(root, -100000000)), `is`(listOf(100000000, -100000000)))
    }

    // 왼쪽 자식의 오른쪽에 삽입
    @Test
    fun `example 09`() {
        val root = treeOf(listOf(5, 3))
        assertThat(toList(sut.insertIntoBST(root, 4)), `is`(listOf(5, 3, null, null, 4)))
    }

    // 오른쪽 자식의 왼쪽에 삽입
    @Test
    fun `example 10`() {
        val root = treeOf(listOf(5, null, 8))
        assertThat(toList(sut.insertIntoBST(root, 6)), `is`(listOf(5, null, 8, 6)))
    }

    // 가장 작은 값 삽입
    @Test
    fun `example 11`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(listOf(4, 2, 7, 1, 3, null, null, 0)))
    }

    // 가장 큰 값 삽입
    @Test
    fun `example 12`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 8)), `is`(listOf(4, 2, 7, 1, 3, null, 8)))
    }

    // 오른쪽 서브트리의 왼쪽에 삽입
    @Test
    fun `example 13`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 6)), `is`(listOf(4, 2, 7, 1, 3, 6)))
    }

    // 음수 삽입
    @Test
    fun `example 14`() {
        val root = treeOf(listOf(4, 2, 7, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, -1)), `is`(listOf(4, 2, 7, 1, 3, null, null, -1)))
    }

    // 깊은 곳에 삽입 - 오른쪽
    @Test
    fun `example 15`() {
        val root = treeOf(listOf(10, 5, 15, null, null, 12, 20))
        assertThat(toList(sut.insertIntoBST(root, 13)), `is`(listOf(10, 5, 15, null, null, 12, 20, null, 13)))
    }

    // 깊은 곳에 삽입 - 왼쪽
    @Test
    fun `example 16`() {
        val root = treeOf(listOf(10, 5, 15, null, null, 12, 20))
        assertThat(toList(sut.insertIntoBST(root, 11)), `is`(listOf(10, 5, 15, null, null, 12, 20, 11)))
    }

    // 포화 이진 트리 - 가장 큰 값
    @Test
    fun `example 17`() {
        val root = treeOf(listOf(8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15))
        assertThat(toList(sut.insertIntoBST(root, 16)), `is`(listOf(8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16)))
    }

    // 포화 이진 트리 - 가장 작은 값
    @Test
    fun `example 18`() {
        val root = treeOf(listOf(8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15))
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(listOf(8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15, 0)))
    }

    // 루트의 빈 오른쪽에 삽입
    @Test
    fun `example 19`() {
        val root = treeOf(listOf(3, 1, null, null, 2))
        assertThat(toList(sut.insertIntoBST(root, 4)), `is`(listOf(3, 1, 4, null, 2)))
    }

    // 오른쪽 자식의 오른쪽에 삽입
    @Test
    fun `example 20`() {
        val root = treeOf(listOf(3, null, 5, 4))
        assertThat(toList(sut.insertIntoBST(root, 6)), `is`(listOf(3, null, 5, 4, 6)))
    }

    // 세 번째 레벨에 삽입
    @Test
    fun `example 21`() {
        val root = treeOf(listOf(50, 30, 70, 20, 40, 60, 80))
        assertThat(toList(sut.insertIntoBST(root, 65)), `is`(listOf(50, 30, 70, 20, 40, 60, 80, null, null, null, null, null, 65)))
    }

    // 오른쪽 자식의 왼쪽 자식에 삽입
    @Test
    fun `example 22`() {
        val root = treeOf(listOf(5, 2, null, 1, 4))
        assertThat(toList(sut.insertIntoBST(root, 3)), `is`(listOf(5, 2, null, 1, 4, null, null, 3)))
    }

    // 노드 3개 - 오른쪽 끝
    @Test
    fun `example 23`() {
        val root = treeOf(listOf(2, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 4)), `is`(listOf(2, 1, 3, null, null, null, 4)))
    }

    // 노드 3개 - 왼쪽 끝
    @Test
    fun `example 24`() {
        val root = treeOf(listOf(2, 1, 3))
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(listOf(2, 1, 3, 0)))
    }

    // 포화 이진 트리 - 가운데 값 1
    @Test
    fun `example 25`() {
        val root = treeOf(listOf(20, 10, 30, 5, 15, 25, 35))
        assertThat(toList(sut.insertIntoBST(root, 17)), `is`(listOf(20, 10, 30, 5, 15, 25, 35, null, null, null, 17)))
    }

    // 포화 이진 트리 - 가운데 값 2
    @Test
    fun `example 26`() {
        val root = treeOf(listOf(20, 10, 30, 5, 15, 25, 35))
        assertThat(toList(sut.insertIntoBST(root, 33)), `is`(listOf(20, 10, 30, 5, 15, 25, 35, null, null, null, null, null, null, 33)))
    }

    // 최대 노드(10000) - 오른쪽 사향 트리에 가장 큰 값
    @Test
    fun `example 27`() {
        val values = listOf(1) + (2..10000).flatMap { listOf(null, it) }
        val root = treeOf(values)
        assertThat(toList(sut.insertIntoBST(root, 10001)), `is`(values + listOf(null, 10001)))
    }

    // 최대 노드(10000) - 오른쪽 사향 트리에 가장 작은 값
    @Test
    fun `example 28`() {
        val root = treeOf(listOf(1) + (2..10000).flatMap { listOf(null, it) })
        val expected = listOf(1, 0, 2, null, null) + (3..10000).flatMap { listOf(null, it) }
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(expected))
    }

    // 최대 노드(10000) - 왼쪽 사향 트리에 가장 작은 값
    @Test
    fun `example 29`() {
        val root = treeOf(listOf(10000) + (9999 downTo 1).flatMap { listOf(it, null) })
        val expected = (listOf(10000) + (9999 downTo 0).flatMap { listOf(it, null) }).dropLast(1)
        assertThat(toList(sut.insertIntoBST(root, 0)), `is`(expected))
    }

    // 최대 노드(10000) - 왼쪽 사향 트리에 가장 큰 값
    @Test
    fun `example 30`() {
        val root = treeOf(listOf(10000) + (9999 downTo 1).flatMap { listOf(it, null) })
        val expected = listOf(10000, 9999, 10001, 9998, null, null, null) + (9997 downTo 1).flatMap { listOf(it, null) }.dropLast(1)
        assertThat(toList(sut.insertIntoBST(root, 10001)), `is`(expected))
    }
}
