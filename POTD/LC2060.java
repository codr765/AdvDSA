public class LC2060 {
    Boolean[][][] dp = new Boolean[41][41][2000];

    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0);
    }

    public boolean solve(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + 1000] != null) {
            return dp[i][j][diff + 1000];
        }

        boolean ans = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            ans = solve(s1, s2, i, j + 1, diff - 1);
        }

        if (!ans && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            ans = solve(s1, s2, i + 1, j, diff + 1);
        }

        if (!ans && diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            ans = solve(s1, s2, i + 1, j + 1, 0);
        }

        return dp[i][j][diff + 1000] = ans;
    }
}