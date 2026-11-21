package com.connor.binarytree;

/**
 * Depth First Search
 * Your task: Given the root of a binary tree, return its maximum depth.
 * The maximum depth is the number of nodes along the longest path from the root node down to any leaf node.
 */

/**
 *     //       1
 *     //      / \
 *     //     2   3
 *     //    /   / \
 *     //   5   4   5
 *     //           /
 *     //          6
 */
public class MaxDepth {
    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;

    }

}
