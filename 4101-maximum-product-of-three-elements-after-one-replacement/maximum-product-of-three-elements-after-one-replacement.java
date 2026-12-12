class Solution {

    public long maxProduct(int a[]) {

        int n = a.length;
        Arrays.sort(a);
        
        int neg = 0, pos = 0;
        for (int i=0; i<n; i++) {

            if (a[i] < 0) {

                neg++;
            } else if (a[i] > 0) {

                pos++;
            }
        }

        if (neg + pos < 2) {

            return 0;
        }

        long ans = Long.MIN_VALUE;

        if (neg >= 2) {

            ans = Math.max(ans, Math.abs((long) a[0] * (long) a[1] * (long) 1e5));
        }

        if (pos >= 2) {

            ans = Math.max(ans, Math.abs((long) a[n - 1] * (long) a[n - 2] * (long) 1e5));
        }

        ans = Math.max(ans, Math.abs((long) a[0] * (long) a[n - 1] * (long) 1e5));

        return ans;
    }
}