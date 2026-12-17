class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }

        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }

        int prev = nums[0];
        int curr = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            int next = Math.max(nums[i] + prev, curr);
            prev = curr;
            curr = next;
        }
        return curr;
    }
}
