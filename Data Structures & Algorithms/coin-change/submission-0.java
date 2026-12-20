class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        
        dp[0] = 0;

        for(int n = 1; n <= amount; n++){
            for(int coin : coins){
                if(coin <= n){
                    dp[n] = Math.min(dp[n], dp[n - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? - 1 : dp[amount];
    }
}
