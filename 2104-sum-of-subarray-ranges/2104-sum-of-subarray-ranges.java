class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;
        int[] stack = new int[n + 1];
        int top = -1;

        for (int right = 0; right <= n; right++) {
            while (top != -1 && (right == n || nums[stack[top]] >= nums[right])) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                answer -= (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack[++top] = right;
        }

        top = -1;

        for (int right = 0; right <= n; right++) {
            while (top != -1 && (right == n || nums[stack[top]] <= nums[right])) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                answer += (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack[++top] = right;
        }

        return answer;
    }
}