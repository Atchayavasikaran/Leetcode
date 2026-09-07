class Solution {
    public int distinctSubseqII(String s) {
        int MOD = 1_000_000_007;
        long[] ends = new long[26];
        long totalCount = 0; 
        
        for (char c : s.toCharArray()) {
            int index = c - 'a';
            long oldEndsCount = ends[index];
            long newEndsCount = (totalCount + 1) % MOD;
            
            ends[index] = newEndsCount;
            totalCount = (totalCount - oldEndsCount + newEndsCount + MOD) % MOD;
        }
        
        return (int) totalCount;
    }
}