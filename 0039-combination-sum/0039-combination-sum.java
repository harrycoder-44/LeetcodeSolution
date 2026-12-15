class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    private void findCombination(int idx, int[] nums, int target,
                                 List<List<Integer>> ans, List<Integer> list) {
        if (idx == nums.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        if (nums[idx] <= target) {
            list.add(nums[idx]);
            findCombination(idx, nums, target - nums[idx], ans, list);
            list.remove(list.size() - 1); 
        }

        findCombination(idx + 1, nums, target, ans, list);
    }
}