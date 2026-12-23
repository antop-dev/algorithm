package com.leetcode

// https://github.com/antop-dev/algorithm/issues/809
class P701 {
    fun insertIntoBST(root: TreeNode?, `val`: Int): TreeNode? {
        if (root == null) {
            return TreeNode(`val`)
        }
        dfs(root, `val`)
        return root
    }

    private fun dfs(root: TreeNode, `val`: Int) {
        if (`val` < root.`val`) {
            root.left?.let {
                dfs(it, `val`)
            } ?: run {
                root.left = TreeNode(`val`)
            }
        } else { // val > root.val
            root.right?.let {
                dfs(it, `val`)
            } ?: run {
                root.right = TreeNode(`val`)
            }
        }
    }

    class TreeNode(var `val`: Int) {
        var left: TreeNode? = null
        var right: TreeNode? = null

        override fun toString(): String {
            return `val`.toString()
        }
    }
}
