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
    // private void preOrder(TreeNode node, List<Integer> result) {
    //     if(node == null) return;
    //     result.add(node.val);
    //     preOrder(node.left, result);
    //     preOrder(node.right, result);
    // }
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;
        ArrayDeque<TreeNode> st = new ArrayDeque<>();
        st.push(root);
        while(!st.isEmpty()) {
            TreeNode top = st.pop();
            if(top.right != null) st.push(top.right);
            if(top.left != null) st.push(top.left);
            result.add(top.val);
        }

        return result;
    }
}