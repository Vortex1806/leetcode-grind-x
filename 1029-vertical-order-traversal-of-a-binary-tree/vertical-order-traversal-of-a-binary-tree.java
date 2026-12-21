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

    private void traverser(TreeNode node, int row, int col, List<int[]> nodes) {
        if(node == null) return;
        int[] values = new int[3];
        values[0] = col;
        values[1] = row;
        values[2] = node.val;
        nodes.add(values);
        traverser(node.left, row+1, col-1, nodes);
        traverser(node.right, row+1, col+1, nodes);
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
            List<List<Integer>> result = new ArrayList<>();
            List<int[]> nodes = new ArrayList<>();
            traverser(root, 0, 0, nodes);

            nodes.sort((a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                if (a[1] != b[1]) return a[1] - b[1];
                return a[2] - b[2];
            });

            int curColumn = nodes.get(0)[0];
            List<Integer> curValues = new ArrayList<>();
            for(int i = 0; i < nodes.size(); i++) {
                if(nodes.get(i)[0] != curColumn) {
                    result.add(new ArrayList<>(curValues));
                    curValues.clear();
                    curColumn = nodes.get(i)[0];  
                } 
                curValues.add(nodes.get(i)[2]);
            }
            result.add(new ArrayList<>(curValues));
            return result;
    }


}