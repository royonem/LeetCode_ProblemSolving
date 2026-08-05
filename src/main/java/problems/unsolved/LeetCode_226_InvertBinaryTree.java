package problems.unsolved;

import tools.TreeNode;

/*
Still mostly needed help from AI. Still struggling understanding trees and recursion.
Revisit later.
 */
public class LeetCode_226_InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode ogLeft = root.left;
        TreeNode ogRight = root.right;

        root.right = invertTree(ogLeft);
        root.left = invertTree(ogRight);
        return root;
    }
}