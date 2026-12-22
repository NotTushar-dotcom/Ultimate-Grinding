class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (diff == 0) {
            boolean res = (i < n && j < m)
                    && s1.charAt(i) == s2.charAt(j)
                    && dfs(i + 1, j + 1, 0);
            return memo[i][j][diff + 1000] = res;
        }

        if (diff > 0) {
            boolean res = (j < m) && dfs(i, j + 1, diff - 1);
            return memo[i][j][diff + 1000] = res;
        }

        boolean res = (i < n) && dfs(i + 1, j, diff + 1);
        return memo[i][j][diff + 1000] = res;
    }
}