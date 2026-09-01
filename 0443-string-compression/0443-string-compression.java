class Solution {
    public int compress(char[] chars) {
        int res = 0;
        int i = 0;
        
        while (i < chars.length) {
            int j = i;
            while (j < chars.length && chars[j] == chars[i]) {
                j++;
            }
            
            chars[res++] = chars[i];
            
            int count = j - i;
            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[res++] = c;
                }
            }
            
            i = j;
        }
        
        return res;
    }
}