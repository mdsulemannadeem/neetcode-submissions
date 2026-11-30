class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        // If target is longer than source, it's impossible to form t
        if (n > m) return 0;

        // dp[j] stores the number of ways to form the first j characters of t
        long[] dp = new long[n + 1];
        
        // An empty string t ("") can always be formed in 1 way (by deleting all chars)
        dp[0] = 1;

        for (int i = 1; i <= m; i++) {
            // Iterate backwards so we don't overwrite values from the previous row (i - 1)
            for (int j = n; j >= 1; j--) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return (int) dp[n];
    }
}
