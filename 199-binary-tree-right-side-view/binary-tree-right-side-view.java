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
    private void levelOrder(TreeNode root, Map<Integer, Integer> mpp) {
        if(root == null) {
            return;
        }
        ArrayDeque<TreeNode> st = new ArrayDeque<>();
        int depth = 0;
        st.offer(root);
        while(!st.isEmpty()) {
            int size = st.size();
            for(int i = 0; i < size; i++) {
                TreeNode temp = st.poll();
                if(!mpp.containsKey(depth)) {
                    mpp.put(depth, temp.val);
                }
                if(temp.right != null) st.offer(temp.right);
                if(temp.left != null) st.offer(temp.left);
            }
            depth++;
        }
        return;
    }
    public List<Integer> rightSideView(TreeNode root) {
        Map<Integer, Integer> mpp = new HashMap<>();
        levelOrder(root, mpp);
        return new ArrayList<>(mpp.values());
    }
}