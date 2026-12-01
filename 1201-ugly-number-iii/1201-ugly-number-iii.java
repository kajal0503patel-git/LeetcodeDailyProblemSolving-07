class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;

        long ab = lcm(A, B);
        long bc = lcm(B, C);
        long ac = lcm(A, C);
        long abc = lcm(ab, C);

        long lo = 1, hi = 2_000_000_000L; // answer is guaranteed to be <= 2 * 10^9

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;

            long count = mid / A + mid / B + mid / C
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                hi = mid;        // mid could be the answer, look left
            } else {
                lo = mid + 1;    // too few ugly numbers, look right
            }
        }
        return (int) lo;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}