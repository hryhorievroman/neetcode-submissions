class Solution {
    public int climbStairs(int n) {
        if (n == 1) {
            return 1;
        };

        if (n == 2) {
            return 2;
        }

        int[] memo = new int[n + 1];
        memo[1] = 1;
        memo[2] = 2;
        return f(n, memo);
    }

    private int f(int n, int[] memo) {
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = f(n - 2, memo) + f(n - 1, memo);

        return memo[n];
    }
}
