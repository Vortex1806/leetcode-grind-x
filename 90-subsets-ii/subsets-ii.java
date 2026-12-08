class Solution {
    public void getSubsets(int ind, int[] nums, List<List<Integer>> result, List<Integer>  curList) {
        result.add(new ArrayList<>(curList));
        for(int i = ind; i < nums.length; i++) {
            if(i > ind && nums[i] == nums[i-1])continue;
            curList.add(nums[i]);
            getSubsets(i+1, nums, result, curList);
            curList.remove(curList.size()-1);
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