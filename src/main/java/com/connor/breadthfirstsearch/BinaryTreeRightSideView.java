package com.connor.breadthfirstsearch;

import com.connor.binarytree.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
*Given the root of a binary tree,
*imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.
*
*        1
*       / \
*      2   4
*     / \   \
*   4        5
*  /
* 2
* return new ArrayList<>(List.of(1, 4, 5, 2));

 ==============================================================
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class BinaryTreeRightSideView {
    //Algorithm
    //Breadth first search and group by level
    //For each level, append the end of the List (or end node of queue)
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return List.of();
        }

        //create level orders
        queue.add(root);
        while(!queue.isEmpty()){
            //Create the level list

            int currentLevelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            for(int i = 0; i < currentLevelSize; i++){
                //Add next level to queue

                TreeNode node = queue.remove();
                currentLevel.add(node.val);
                if(node.left != null){
                    queue.add(node.left);
                }
                if(node.right != null){
                    queue.add(node.right);
                }
            }
            levels.add(currentLevel);
        }

        //create right side view of outermost nodes
        return createRightSideView(levels);
    }

    public List<Integer> createRightSideView(List<List<Integer>> levels) {
        List<Integer> rightSideView = new ArrayList<>();
        for(List<Integer> level : levels){
            rightSideView.add(level.getLast());
        }

        return rightSideView;
    }
}
