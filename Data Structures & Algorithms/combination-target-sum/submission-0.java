class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(
        int[] nums, int index, int target, List<Integer> curr, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
        }

        for (int i = index; i < nums.length; i++) {
            if (nums[i] <= target) {
                curr.add(nums[i]);
                backtrack(nums, i, target - nums[i], curr, result);
                curr.remove(curr.size() - 1);
                //curr.remove(new Integer(nums[i]));  vs curr.remove(nums[i]);
            }
        }
    }
}