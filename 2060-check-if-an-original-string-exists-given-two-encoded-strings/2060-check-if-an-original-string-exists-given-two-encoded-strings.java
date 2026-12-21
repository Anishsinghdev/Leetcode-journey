class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff ranges from -999 to +999, offset by 1000 to fit array indices [0..2000]
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        // Return cached result if state was already visited
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> parse up to 3 consecutive digits (since max consecutive digits <= 3)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse up to 3 consecutive digits
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: Both are letters (or one string is exhausted) -> resolve remaining wildcard balance
        else {
            if (diff > 0) {
                // s1 has extra wildcard characters; consume 1 letter from s2
                if (j < m) {
                    res = dfs(s1, s2, i, j + 1, diff - 1, memo);
                }
            } else if (diff < 0) {
                // s2 has extra wildcard characters; consume 1 letter from s1
                if (i < n) {
                    res = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            } else {
                // diff == 0: both letters must exist and match identically
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                    res = dfs(s1, s2, i + 1, j + 1, 0, memo);
                }
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
