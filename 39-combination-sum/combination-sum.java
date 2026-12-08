class Solution {

    public void getSubsets(int ind, int[] nums, int target, List<List<Integer>> result, List<Integer>  curList) {
        if(target == 0) {
            result.add(new ArrayList<>(curList));
            return;
        }
        if(target < 0)return;
        if(ind == nums.length) return;
        if(target >= nums[ind]) {
            curList.add(nums[ind]);
            getSubsets(ind, nums, target-nums[ind], result, curList);
            curList.remove(curList.size()-1);
        }
        getSubsets(ind+1, nums, target, result, curList);
    }


    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();
        getSubsets(0, candidates, target, result, currentList);
        return result;
    }
}