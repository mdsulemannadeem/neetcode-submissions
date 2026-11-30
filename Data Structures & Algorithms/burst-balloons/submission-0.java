class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        
        // Pad the array with 1s on both ends to handle boundary bursts cleanly
        int[] balloons = new int[n + 2];
        balloons[0] = 1;
        balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            balloons[i + 1] = nums[i];
        }

        // dp[left][right] stores the max coins obtained by bursting all balloons
        // strictly between index 'left' and index 'right' (exclusive)
        int[][] dp = new int[n + 2][n + 2];

        // Iterate over all possible subrange lengths (from 1 up to n)
        for (int len = 1; len <= n; len++) {
            for (int left = 0; left <= n - len; left++) {
                int right = left + len + 1;

                // Try every balloon 'k' between left and right as the LAST one to burst
                for (int k = left + 1; k < right; k++) {
                    int coins = balloons[left] * balloons[k] * balloons[right];
                    int total = dp[left][k] + coins + dp[k][right];
                    dp[left][right] = Math.max(dp[left][right], total);
                }
            }
        }

        return dp[0][n + 1];
    }
}
