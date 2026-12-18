class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int l = nums.length;
        if (l == 1)
            return nums[0];

        return Math.max(helper(nums, 0, nums.length - 1), helper(nums, 1, nums.length));
    }

    private int helper(int[] arr, int start, int end) {
        int prev = 0;
        int curr = 0;

        for (int i = start; i < end; i++) {
            int temp = Math.max(arr[i] + prev, curr);
            prev = curr;
            curr = temp;
        }

        return curr;
    }
}
