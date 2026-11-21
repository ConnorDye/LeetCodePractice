package com.connor.breadthfirstsearch;

import com.connor.binarytree.TreeNode;
import org.junit.jupiter.api.Test;

public class BinaryTreeRightSideViewTest {
    @Test
    public void rightSideViewTest(){
        BinaryTreeRightSideView rightSideView = new BinaryTreeRightSideView();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);
        rightSideView.rightSideView(root);
    }


}
