package problems.unsolved;

import tools.TreeNode;

/*
Given the roots of two binary trees p and q, write a function to check if they are the same or not.
Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

Unsolved. Asked AI for advice and it basically spit out the answer so I can't consider this solved.
Study the code and revisit later.
 */

public class LeetCode_100_SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null || p.val != q.val) return false;

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
