class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<Integer>(), result);
        return result;
    }

    private void backtrack(int[] arr, int index, List<Integer> curr, List<List<Integer>> result) {
        if (!result.contains(curr)) {
            result.add(new ArrayList<>(curr));
        }

        for (int i = index; i < arr.length; i++) {
            curr.add(arr[i]);
            backtrack(arr, i + 1, curr, result);
            curr.remove(curr.size() - 1);
        }
    }
}
