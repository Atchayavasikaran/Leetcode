class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n + 1];
        
        
        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        
        dp[0] = 0;
        
        
        for (int j = 1; j <= n; j++) {
            
            for (int i = Math.max(0, j - 3); i < j; i++) {
                
               
                int jumpCost = costs[j - 1] + (j - i) * (j - i);
                
                if (dp[i] != Integer.MAX_VALUE) {
                    dp[j] = Math.min(dp[j], dp[i] + jumpCost);
                }
            }
        }
        
        return dp[n];
    }
}