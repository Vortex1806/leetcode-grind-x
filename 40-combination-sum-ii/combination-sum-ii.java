class Solution {
    private void getCombinationSum(int ind, int[] nums, int target, List<List<Integer>> result, List<Integer> currentList) {
        if(target == 0) {
            result.add(new ArrayList<>(currentList));
            return;
        }
        if(target < 0)return;
        
        for(int i = ind; i < nums.length; i++) {
            if(nums[i] > target) return;
            if(i > ind && nums[i] == nums[i-1]) continue;
            currentList.add(nums[i]);
            getCombinationSum(i+1, nums, target-nums[i], result, currentList);
            currentList.remove(currentList.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        getCombinationSum(0, candidates, target, result, new ArrayList<>());
        return result;
    }
}