package com.leetcode

// https://github.com/antop-dev/algorithm/issues/807
class P3002 {
    fun maximumSetSize(nums1: IntArray, nums2: IntArray): Int {
        val half = nums1.size / 2
        val only1 = nums1.toMutableSet()
        val only2 = nums2.toMutableSet()
        val comm = only1.intersect(only2)
        for (num in comm) {
            only1 -= num
            only2 -= num
        }
        val a = minOf(only1.size, half)
        val b = minOf(only2.size, half)
        val c = minOf(comm.size, (half - a) + (half - b))
        return a + b + c
    }
}
