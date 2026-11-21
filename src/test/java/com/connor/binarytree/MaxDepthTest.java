package com.connor.binarytree;

import com.connor.binarytree.MaxDepth;
import com.connor.binarytree.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxDepthTest {

    @Test
    public void testTreeWithSingleNode() {
        TreeNode root = new TreeNode(1);

        assertEquals(1, MaxDepth.maxDepth(root));
    }

    @Test
    public void testTreeWithMultipleNodes() {
        //       1
        //      / \
        //     2   3
        //        /
        //       4

        TreeNode root = new TreeNode(
                1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4), null)
        );

        assertEquals(3, MaxDepth.maxDepth(root));
    }

    @Test
    public void testTreeWithDeeperNodes() {
        //       1
        //      / \
        //     2   3
        //        /
        //       4
        //      /
        //     5
        //    /
        //   6

        TreeNode root = new TreeNode(
                1,
                new TreeNode(2),
                new TreeNode(
                        3,
                        new TreeNode(4, new TreeNode(5, new TreeNode(6), null), null),
                        null
                )
        );

        assertEquals(5, MaxDepth.maxDepth(root));
    }

    @Test
    public void testTreeWithNullRoot() {


        assertEquals(0, MaxDepth.maxDepth(null));
    }
}