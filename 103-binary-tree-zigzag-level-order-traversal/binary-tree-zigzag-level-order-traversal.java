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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null ) return result;
        boolean reverse = false;
        ArrayDeque<TreeNode> st = new ArrayDeque<>();
        st.offer(root);
        while(!st.isEmpty()) {
            int elements = st.size();
            ArrayList<Integer> temp = new ArrayList<>();
            for(int i = 0; i < elements; i++) {
                TreeNode value = st.poll();
                if(value.left != null) st.offer(value.left);
                if(value.right != null) st.offer(value.right);
                temp.add(value.val);
            }
            if(reverse) {
                Collections.reverse(temp);
            }
            reverse = !reverse;
            result.add(temp);
        }
        return result;

    }
}