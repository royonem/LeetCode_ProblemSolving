package problems.unsolved;

import tools.TreeNode;

/*
Thought Process: First thought is, do I have to make a recursion method like the previous tree question?
I need to track and compare depths, so I make variables for both. I don't think this requires recursion.
I spent an hour trying to solve it without recursion. i had something that felt like it could work but
was not panning out. Apparently the way to solve all tree problems is with recursion. I'll chock this as
a failure.
 */

public class LeetCode_104_MaximumDepthBinaryTree {
    // Without recursion = failed (on the right track but not worth pursuing)
    public int maxDepth(TreeNode root) {
        int maxDepth = 0;
        int searchLevel = 0;
        int counter = 0;
        boolean leftTrueRightFalse = true;

        if (root == null) {
            return 0;
        }

        while (counter != 2) {
            int depth = 1;
            TreeNode current = root;
            while (current.left != null || current.right != null) {
                if (depth == searchLevel) {
                    if (current.right == null) {
                        break;
                    }
                    current = current.right;
                    leftTrueRightFalse = false;
                    depth++;
                    continue;
                }

                if (current.left == null) {
                    depth++;
                    current = current.right;
                    leftTrueRightFalse = false;
                } else {
                    depth++;
                    current = current.left;
                    leftTrueRightFalse = true;
                }
            }
            maxDepth = Math.max(depth, maxDepth);
            searchLevel = leftTrueRightFalse ? depth - 1 : depth - 2;
            searchLevel = Math.max(1, searchLevel);
            if (searchLevel == 1) {
                counter++;
            }
        }
        return maxDepth;
    }

    public int maxDepthSolution(TreeNode root) {
        // Base case: if the node is null, its depth is 0
        if (root == null) return 0;

        // Recursively find the depth of the left and right subtrees
        int leftDepth = maxDepthSolution(root.left);
        int rightDepth = maxDepthSolution(root.right);

        // The max depth at this node is 1 (for the node itself) plus the greater of the two child depths
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
