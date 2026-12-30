package com.leetcode

// https://github.com/antop-dev/algorithm/issues/806
class P2486 {
    fun appendCharacters(s: String, t: String): Int {
        var i = 0
        var j = 0
        while (i < s.length && j < t.length) {
            if (s[i] == t[j]) {
                j++
            }
            i++
        }
        return t.length - j
    }
}
