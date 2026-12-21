class Solution {
    public int maxProduct(int[] nums) {
        int leftSum = 1;
        int rightSum = 1;
        int result = nums[0];

        for (int left = 0, right = nums.length - 1; left < nums.length && right >= 0;
            left++, right--) {
            leftSum = leftSum == 0 ? 1 : leftSum;
            rightSum = rightSum == 0 ? 1 : rightSum;

            leftSum *= nums[left];
            rightSum *= nums[right];

            result = Math.max(result, Math.max(leftSum, rightSum));
        }
        return result;
    }
}
