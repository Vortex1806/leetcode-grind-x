class Solution {
    public void generateAllPermutations(int ind, int[] nums, int[] map, List<List<Integer>> result, List<Integer> ds) {
        if(ds.size() == nums.length) {
            result.add(new ArrayList<>(ds));
            return;
        }
        for(int i = 0; i < nums.length; i++) {
            if(map[i] == 1) continue;
            map[i] = 1;
            ds.add(nums[i]);
            generateAllPermutations(i+1, nums, map, result, ds);
            map[i] = 0;
            ds.remove(ds.size()-1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generateAllPermutations(0, nums, new int[nums.length], result, new ArrayList<>());
        return result;
    }
}