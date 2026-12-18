class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        if (nums.length == 1)
            return nums[0];
        if (nums.length == 2)
            return Math.max(nums[0], nums[1]);

        return Math.max(helper(Arrays.copyOfRange(nums, 1, nums.length)),
            helper(Arrays.copyOfRange(nums, 0, nums.length - 1)));
    }

    int helper(int[] arr) {
        int prev = arr[0];
        int curr = Math.max(arr[0], arr[1]);
        for (int i = 2; i < arr.length; i++) {
            int temp = Math.max(arr[i] + prev, curr);
            prev = curr;
            curr = temp;
        }
        return curr;
    }
}
