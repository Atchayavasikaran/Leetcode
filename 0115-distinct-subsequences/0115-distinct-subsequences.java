class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        if (m < n) return 0;
        
        // dp[j] represents the number of distinct subsequences of s forming t[0...j-1]
        int[] dp = new int[n + 1];
        
        // Base case: empty string t can be formed 1 way
        dp[0] = 1;
        
        for (int i = 1; i <= m; i++) {
            // Traverse backwards to avoid overwriting values needed from the previous row
            for (int j = n; j >= 1; j--) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        
        return dp[n];
    }
}