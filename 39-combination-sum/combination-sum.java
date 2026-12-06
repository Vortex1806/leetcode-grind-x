class Solution {
    private void getCombinationSum(int ind, int[] nums, int target, List<List<Integer>> result, List<Integer> currentList) {
        if(target == 0) {
            result.add(new ArrayList<>(currentList));
            return;
        }
        if(target < 0)return;
        
        for(int i = ind; i < nums.length; i++) {
            if(nums[i] > target) return;
            currentList.add(nums[i]);
            getCombinationSum(i, nums, target-nums[i], result, currentList);
            currentList.remove(currentList.size()-1);
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        getCombinationSum(0, candidates, target, result, new ArrayList<>());
        return result;
    }
}