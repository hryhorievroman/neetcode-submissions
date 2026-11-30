class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(
        int[] arr, int index, int target, List<Integer> curr, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
        }

        for (int i = index; i < arr.length; i++) {
            if (arr[i] <= target) {
                curr.add(arr[i]);
                backtrack(arr, i, target - arr[i], curr, result);
                curr.remove(curr.size() - 1);
            }
        }
    }
}
