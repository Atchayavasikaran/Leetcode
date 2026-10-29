import java.math.BigInteger;

class Solution {
    public String smallestGoodBase(String nStr) {
        long n = Long.parseLong(nStr);
        int maxM = (int) (Math.log(n) / Math.log(2));

        for (int m = maxM; m >= 1; m--) {
            long k = binarySearch(n, m);
            if (k != -1) {
                return String.valueOf(k);
            }
        }

        return String.valueOf(n - 1);
    }

    private long binarySearch(long n, int m) {
        long left = 2;
        long right = (long) (Math.pow(n, 1.0 / m) + 1);

        while (left <= right) {
            long mid = left + (right - left) / 2;
            BigInteger sum = BigInteger.ZERO;
            BigInteger base = BigInteger.valueOf(mid);
            BigInteger term = BigInteger.ONE;

            for (int i = 0; i <= m; i++) {
                sum = sum.add(term);
                if (i < m) {
                    term = term.multiply(base);
                }
            }

            BigInteger target = BigInteger.valueOf(n);
            int cmp = sum.compareTo(target);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}