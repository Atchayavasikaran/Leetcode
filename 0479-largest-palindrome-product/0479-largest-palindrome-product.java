class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9;
        }

        long max = (long) Math.pow(10, n) - 1;
        long min = (long) Math.pow(10, n - 1);

        for (long i = max; i >= min; i--) {
            long palindrome = buildPalindrome(i);
            for (long j = max; j * j >= palindrome; j--) {
                if (palindrome % j == 0) {
                    return (int) (palindrome % 1337);
                }
            }
        }

        return -1;
    }

    private long buildPalindrome(long n) {
        String s = Long.toString(n);
        String rev = new StringBuilder(s).reverse().toString();
        return Long.parseLong(s + rev);
    }
}