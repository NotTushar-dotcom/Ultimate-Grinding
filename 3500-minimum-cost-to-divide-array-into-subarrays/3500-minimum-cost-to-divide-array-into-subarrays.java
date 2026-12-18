class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long totalC = C[n];
        long[] dp = new long[n + 1];
        int[] q = new int[n + 1];
        int head = 0;
        int tail = 1;

        for (int r = 1; r <= n; r++) {
            long pr = P[r];
            long cr = C[r];
            long slope = pr + k;

            while (tail - head >= 2) {
                int a = q[head];
                int b = q[head + 1];
                if (dp[b] - dp[a] <= slope * (C[b] - C[a])) {
                    head++;
                } else {
                    break;
                }
            }

            int j = q[head];
            dp[r] = dp[j] + pr * (cr - C[j]) + k * (totalC - C[j]);

            while (tail - head >= 2) {
                int a = q[tail - 2];
                int b = q[tail - 1];
                if ((dp[b] - dp[a]) * (cr - C[b]) >= (dp[r] - dp[b]) * (C[b] - C[a])) {
                    tail--;
                } else {
                    break;
                }
            }

            q[tail++] = r;
        }

        return dp[n];
    }
}