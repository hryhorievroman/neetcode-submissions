class Solution {
    public int maxProduct(int[] nums) {
        int leftP = 1;
        int rightP = 1;
        int result = nums[0];

        for (int i = 0, j = nums.length - 1; i < nums.length && j >= 0; i++, j--) {
            leftP = leftP == 0 ? 1 : leftP;
            rightP = rightP == 0 ? 1 : rightP;

            leftP *= nums[i];
            rightP *= nums[j];

            result = Math.max(result, Math.max(leftP, rightP));
        }

        return result;
    }
}
