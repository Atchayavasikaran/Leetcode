class Solution {
    public int reverseDegree(String s) {
        int ans=0;
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i);

            int rev=26-(ch-'a');

            int pos=i+1;

            ans +=rev*pos;
        }
        return ans;
    }
}