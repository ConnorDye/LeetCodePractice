package com.connor.binarytree;

/**
 * A valid BST must satisfy these rules:
 * - Every value in a node's left subtree must be less than the node's value.
 * - Every value in a node's right subtree must be greater than the node's value.
 * - Both subtrees must also satisfy these rules.
 * - Assume all values must be unique.
 */
public class isValidBST {

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }

        // Current node must be strictly within its valid range
        if (node.val <= min || node.val >= max) {
            return false;
        }

        // Left subtree: values must be less than the current node
        // Right subtree: values must be greater than the current node
        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }

}
