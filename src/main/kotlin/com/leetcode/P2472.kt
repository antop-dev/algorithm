package com.leetcode

// https://github.com/antop-dev/algorithm/issues/789
class P2472 {
    fun maxPalindromes(s: String, k: Int): Int {
        val n = s.length
        var ans = 0
        var i = 0
        while (i < n - k + 1) {
            when {
                isPalindrome(s, i, k) -> {
                    ans++
                    i += k
                }

                i + k < n && isPalindrome(s, i, k + 1) -> {
                    ans++
                    i += k + 1
                }

                else -> i++
            }
        }
        return ans
    }

    private fun isPalindrome(s: String, i: Int, k: Int): Boolean {
        var left = i
        var right = i + k - 1
        while (left < right) {
            if (s[left] != s[right]) {
                return false
            }
            left++
            right--
        }
        return true
    }
}
