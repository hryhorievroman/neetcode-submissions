class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backtrack(nums, visited, new ArrayList<Integer>(), result);
        return result;
    }

    private void backtrack(
        int[] arr, boolean[] visited, List<Integer> curr, List<List<Integer>> result) {
        if (curr.size() == arr.length) {
            result.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                curr.add(arr[i]);
                backtrack(arr, visited, curr, result);
                curr.remove(curr.size() - 1);
                visited[i] = false;
            }
        }
    }
}
