package com.connor.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * A valid BST must satisfy these rules:
 * - Every value in a node's left subtree must be less than the node's value.
 * - Every value in a node's right subtree must be greater than the node's value.
 * - Both subtrees must also satisfy these rules.
 * - Assume all values must be unique.
 */
public class isValidBSTTest {
    @Test
    public void validBSTTest() {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        assertTrue(isValidBST.isValidBST(root));
    }

    @Test
    public void invalidBSTTest() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        assertFalse(isValidBST.isValidBST(root));
    }

    @Test
    public void nullRootBSTTest() {
        assertTrue(isValidBST.isValidBST(null));
    }

    @Test
    public void invalidSubtreeTest(){
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(2);
        root.right = new TreeNode(11);
        root.left.left = new TreeNode(15);
        assertFalse(isValidBST.isValidBST(root));
    }

    @Test
    public void validSubtreeTest(){
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(11);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(6);
        assertTrue(isValidBST.isValidBST(root));
    }
}
