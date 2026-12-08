class Solution {

    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long sum = 0;
        long pre[] = new long[n + 1];

        for (int i=0; i<n; i++) {

            sum += nums[i];
            pre[i + 1] = pre[i] + nums[i];
        }

        long val[] = new long[n];

        for (int i=0; i<n; i++) {

            val[i] = i < n - 1 ? Math.abs(pre[i + 1] / (i + 1) - (sum - pre[i + 1]) / (n - 1 - i)) : pre[i + 1] / (i + 1);
        }

        long curr = Long.MAX_VALUE;
        int idx = n;

        for (int i=0; i<n; i++) {

            if (val[i] < curr) {

                curr = val[i];
                idx = i;
            }
        }

        return idx;
    }
}