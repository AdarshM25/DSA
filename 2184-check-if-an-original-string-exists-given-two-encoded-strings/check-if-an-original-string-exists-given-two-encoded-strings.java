class Solution {
    String s1, s2;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        dp = new Boolean[s1.length() + 1]
                        [s2.length() + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + 1000] != null) {
            return dp[i][j][diff + 1000];
        }

        // Process digits in s1
        if (diff <= 0) {
            int num = 0;

            for (int p = i; p < s1.length()
                    && Character.isDigit(s1.charAt(p)); p++) {

                num = num * 10 + s1.charAt(p) - '0';

                if (dfs(p + 1, j, diff + num)) {
                    return dp[i][j][diff + 1000] = true;
                }
            }
        }

        // Process digits in s2
        if (diff >= 0) {
            int num = 0;

            for (int p = j; p < s2.length()
                    && Character.isDigit(s2.charAt(p)); p++) {

                num = num * 10 + s2.charAt(p) - '0';

                if (dfs(i, p + 1, diff - num)) {
                    return dp[i][j][diff + 1000] = true;
                }
            }
        }

        // Match a character from s1
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return dp[i][j][diff + 1000] = true;
            }
        }

        // Match a character from s2
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return dp[i][j][diff + 1000] = true;
            }
        }

        // Match two actual characters
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0)) {
                return dp[i][j][diff + 1000] = true;
            }
        }

        return dp[i][j][diff + 1000] = false;
    }
}