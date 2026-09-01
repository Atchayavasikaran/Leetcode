class Solution {
    public int findSubstringInWraproundString(String s) {
        if (s == null || s.length() == 0) return 0;
        
        int[] count = new int[26];
        int currentLength = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) == 1 || (s.charAt(i - 1) == 'z' && s.charAt(i) == 'a'))) {
                currentLength++;
            } else {
                currentLength = 1;
            }
            
            int index = s.charAt(i) - 'a';
            count[index] = Math.max(count[index], currentLength);
        }
        
        int total = 0;
        for (int i = 0; i < 26; i++) {
            total += count[i];
        }
        
        return total;
    }
}