class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] mp = new boolean[128][128];
        for (int i = 0; i < mappings.length; i++) {
            mp[mappings[i][0]][mappings[i][1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        for (int i = 0; i <= n - m; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (c1 != c2 && !mp[c2][c1]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }
        
        return false;
    }
}