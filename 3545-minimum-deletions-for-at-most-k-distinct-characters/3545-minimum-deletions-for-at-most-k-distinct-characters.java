import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;
        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int deletions = 0;
        int toRemove = distinct - k;

        for (int count : freq) {
            if (count > 0) {
                deletions += count;
                toRemove--;
                if (toRemove == 0) {
                    break;
                }
            }
        }

        return deletions;
    }
}