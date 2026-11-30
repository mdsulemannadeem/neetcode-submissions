class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[j] represents the min operations to convert word1[0...i-1] to word2[0...j-1]
        int[] dp = new int[n + 1];

        // Base case: converting an empty word1 to word2[0...j-1] requires j insertions
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            // prev stores dp[i - 1][j - 1] (top-left diagonal in a 2D DP table)
            int prev = dp[0];
            
            // Base case: converting word1[0...i-1] to an empty word2 requires i deletions
            dp[0] = i;

            for (int j = 1; j <= n; j++) {
                // Save current dp[j] (which is dp[i - 1][j]) before overwriting it
                int temp = dp[j];

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // Characters match; no new operation needed
                    dp[j] = prev;
                } else {
                    // Take the minimum of Replace (prev), Delete (dp[j]), or Insert (dp[j - 1])
                    dp[j] = 1 + Math.min(prev, Math.min(dp[j], dp[j - 1]));
                }

                // Update prev for the next column
                prev = temp;
            }
        }

        return dp[n];
    }
}
