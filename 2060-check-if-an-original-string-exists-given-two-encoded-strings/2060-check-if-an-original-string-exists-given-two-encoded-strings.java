class Solution {

      private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;
    public boolean possiblyEquals(String s1, String s2) {
                this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        // diff ranges from -999 to +999 -> offset by 1000 (size 2000)
        this.memo = new Boolean[n + 1][m + 1][2000];
        
        return dfs(0, 0, 0);
    }

        private boolean dfs(int i, int j, int diff) {
        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit and s1 is behind or tied (diff <= 0)
        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }
        // Case 2: s2[j] is a digit and s2 is behind or tied (diff >= 0)
        else if (j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }
        // Case 3: Both are aligned (diff == 0) and point to matching letters
        else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                return memo[i][j][diff + 1000] = dfs(i + 1, j + 1, 0);
            }
        }
        // Case 4: s1 has extra wildcards (diff > 0) to absorb a letter in s2
        else if (diff > 0) {
            if (j < m && !Character.isDigit(s2.charAt(j))) {
                return memo[i][j][diff + 1000] = dfs(i, j + 1, diff - 1);
            }
        }
        // Case 5: s2 has extra wildcards (diff < 0) to absorb a letter in s1
        else { // diff < 0
            if (i < n && !Character.isDigit(s1.charAt(i))) {
                return memo[i][j][diff + 1000] = dfs(i + 1, j, diff + 1);
            }
        }

        return memo[i][j][diff + 1000] = false;

        }
}