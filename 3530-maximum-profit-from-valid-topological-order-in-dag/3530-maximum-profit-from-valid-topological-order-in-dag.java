class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= 1 << e[0];
        }

        int total = 1 << n;
        int[] dp = new int[total];
        for (int i = 1; i < total; i++) {
            dp[i] = -1;
        }

        int full = total - 1;
        for (int mask = 0; mask < total; mask++) {
            int cur = dp[mask];
            if (cur == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            int rem = full ^ mask;
            while (rem != 0) {
                int bit = rem & -rem;
                int i = Integer.numberOfTrailingZeros(bit);
                if ((mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | bit;
                    int nextVal = cur + score[i] * pos;
                    if (nextVal > dp[nextMask]) {
                        dp[nextMask] = nextVal;
                    }
                }
                rem ^= bit;
            }
        }

        return dp[full];
    }
}