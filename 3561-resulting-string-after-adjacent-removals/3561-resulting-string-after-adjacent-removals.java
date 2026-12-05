class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int len = stack.length();
            if (len > 0 && isConsecutive(stack.charAt(len - 1), curr)) {
                stack.deleteCharAt(len - 1);
            } else {
                stack.append(curr);
            }
        }
        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}