class Solution {
    public void getSubsets(int ind, int[] nums, List<List<Integer>> result, List<Integer> currentList) {
        result.add(new ArrayList<>(currentList));
        for(int i = ind; i < nums.length; i++) {
            if(i > ind && nums[i] == nums[i-1])continue;
            currentList.add(nums[i]);
            getSubsets(i+1, nums, result, currentList);
            currentList.remove(currentList.size()-1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();
        Arrays.sort(nums);
        getSubsets(0, nums, result, currentList);
        return result;
    }
}