class Solution {

    long gcd(long a, long b) {
    
        return b == 0 ? Math.abs(a) : gcd(b, a % b);
    }

    long lcm(long x, long y) {
     
        return (x / gcd(x, y)) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
    
        long lab = lcm(a, b), lac = lcm(a, c), lbc = lcm(b, c), labc = lcm(lab, c);

        long lo = 1, hi = 2000000000L;
        while (lo < hi) {
            
            long mid = lo + (hi - lo) / 2;

            if (mid / a + mid / b + mid / c - mid / lab - mid / lac - mid / lbc + mid / labc >= n) {
            
                hi = mid;
            } else {
            
                lo = mid + 1;
            }
        }

        return (int) lo;
    }
}