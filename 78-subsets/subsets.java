class Solution {
    public void getSubsets(int ind, int[] nums, List<List<Integer>> result, List<Integer> currentList) {
        if(ind == nums.length) {
            result.add(new ArrayList<>(currentList));
            return;
        }
        currentList.add(nums[ind]);
        getSubsets(ind+1, nums, result, currentList);
        currentList.remove(currentList.size()-1);
        getSubsets(ind+1, nums, result, currentList);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();

        getSubsets(0, nums, result, currentList);
        return result;
    }
}