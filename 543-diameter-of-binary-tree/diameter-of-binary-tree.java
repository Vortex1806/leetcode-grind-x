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
    private int height(TreeNode root) {
        if(root == null) return 0;
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    private int diameterPerNode(TreeNode root) {
        if(root == null) return 0;
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return leftHeight + rightHeight;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        int diameter=0;
        ArrayDeque<TreeNode> st = new ArrayDeque<>();
        st.push(root);
        while(!st.isEmpty()) {
            TreeNode toCheck = st.pop();
            diameter = Math.max(diameter, diameterPerNode(toCheck));
            if(toCheck.left != null) st.push(toCheck.left);
            if(toCheck.right != null) st.push(toCheck.right);
        }
        return diameter;
    }
}