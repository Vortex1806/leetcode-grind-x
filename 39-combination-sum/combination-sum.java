class Solution {
    private void getCombinationSum(int ind, int[] nums, int target, List<List<Integer>> result, List<Integer> currentList) {
        if(ind == nums.length) {
            if(target == 0) {
                result.add(new ArrayList<>(currentList));
            }
            return;
        }

        if(target >= nums[ind]) {
            currentList.add(nums[ind]);
            getCombinationSum(ind, nums, target-nums[ind], result, currentList);
            currentList.remove(currentList.size()-1);
        }
        getCombinationSum(ind+1, nums, target, result, currentList);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        getCombinationSum(0, candidates, target, result, new ArrayList<>());
        return result;
    }
}