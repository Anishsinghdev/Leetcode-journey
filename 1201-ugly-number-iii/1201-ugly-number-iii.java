class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Precompute pairwise and triple LCMs using long to prevent overflow
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        // Search space guaranteed by constraints: [1, 2 * 10^9]
        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            // Count how many ugly numbers are <= mid using Inclusion-Exclusion
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        // Divide before multiplying to avoid 64-bit overflow
        return (x / gcd(x, y)) * y;
    }
}
