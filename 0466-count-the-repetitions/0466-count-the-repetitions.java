class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        if (n1 == 0) return 0;
        
        int[] repeatCount = new int[n1 + 1];
        int[] nextIndex = new int[n1 + 1];
        int j = 0, count = 0;
        
        for (int k = 1; k <= n1; ++k) {
            for (int i = 0; i < s1.length(); ++i) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    j++;
                    if (j == s2.length()) {
                        j = 0;
                        count++;
                    }
                }
            }
            repeatCount[k] = count;
            nextIndex[k] = j;
            
            for (int start = 0; start < k; ++start) {
                if (nextIndex[start] == j) {
                    int interval = k - start;
                    int repeat = (n1 - start) / interval;
                    int patternCount = (repeatCount[k] - repeatCount[start]) * repeat;
                    int remainCount = repeatCount[start + (n1 - start) % interval];
                    return (patternCount + remainCount) / n2;
                }
            }
        }
        
        return repeatCount[n1] / n2;
    }
}