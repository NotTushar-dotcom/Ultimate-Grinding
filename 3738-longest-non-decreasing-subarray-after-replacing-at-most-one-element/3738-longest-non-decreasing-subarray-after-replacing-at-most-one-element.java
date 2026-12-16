class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, pref[i]);
        }

        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        maxLen = Math.max(maxLen, Math.max(pref[n - 2] + 1, suff[1] + 1));

        for (int i = 1; i < n - 1; i++) {
            maxLen = Math.max(maxLen, Math.max(pref[i - 1] + 1, suff[i + 1] + 1));
            if (nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return maxLen;
    }
}