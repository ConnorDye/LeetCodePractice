package com.connor.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class isSameTree {
    @Test
    public void isSameTreeTest(){
        TreeNode p = new TreeNode(1);
        TreeNode q = new TreeNode(2);
        TreeNode root = new TreeNode(3);
        root.left = p;
        root.right = q;

        assertTrue(SameTree.isSameTree(root,root));
    }
}
