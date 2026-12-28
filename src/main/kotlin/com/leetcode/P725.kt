package com.leetcode

// https://github.com/antop-dev/algorithm/issues/811
class P725 {
    fun splitListToParts(head: ListNode?, k: Int): Array<ListNode?> {
        val n = length(head) // 길이
        val q = n / k
        var r = n % k

        var prev: ListNode? = null
        var curr = head
        var anchor = 0
        var i = 0 // 현재 노드 위치
        var next = 0 // 다음 잘리는 위치
        val ans = Array<ListNode?>(k) { null }
        while (curr != null) {
            if (i == next) {
                ans[anchor++] = curr
                prev?.next = null

                next += q
                if (r > 0) {
                    next++
                    r--
                }
            }
            i++
            prev = curr
            curr = curr.next
        }
        return ans
    }

    private fun length(head: ListNode?): Int {
        var n = 0
        var node = head
        while (node != null) {
            n++
            node = node.next
        }
        return n
    }

    class ListNode(var `val`: Int) {
        var next: ListNode? = null
    }
}
