/**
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
class Solution {
    int maxLength = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root, maxLength);
        return maxLength;

       
    }

    public int height(TreeNode root, int maxValue) {
        if(root == null) return 0;
        int left = height(root.left, maxValue);
        int right = height(root.right, maxValue);
        maxLength = Math.max(maxLength, left + right);
        return 1 + Math.max(left, right);
    }
}