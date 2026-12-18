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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        ArrayDeque<TreeNode>  st = new ArrayDeque<>();
        if(root == null)return result;
        st.push(root);
        while(!st.isEmpty()) {
            TreeNode top = st.pop();
            if(top.left != null) st.push(top.left);
            if(top.right!= null) st.push(top.right);
            result.add(top.val);
        }
        Collections.reverse(result);
        return result;
    }
}