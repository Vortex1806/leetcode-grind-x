class Solution {
    public void generateAllPermutations(int ind, int[] nums, List<List<Integer>> result, List<Integer> copy) {
        if(ind == nums.length-1) {
            result.add(new ArrayList<>(copy));
            return;
        }
        for(int i = ind; i < nums.length; i++) {
            Collections.swap(copy, ind, i);
            generateAllPermutations(ind+1, nums, result, copy);
            Collections.swap(copy, ind, i);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> copy = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            copy.add(nums[i]);
        }
        generateAllPermutations(0, nums, result, copy);
        return result;
    }
}