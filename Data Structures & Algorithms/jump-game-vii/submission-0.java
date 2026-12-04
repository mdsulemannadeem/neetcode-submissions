class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        if (s.charAt(n - 1) != '0') {
            return false;
        }

        boolean[] dp = new boolean[n];
        dp[0] = true;

        int reachableInWindow = 0;
        for (int i = 1; i < n; i++) {
            if (i - minJump >= 0 && dp[i - minJump]) {
                reachableInWindow++;
            }
            if (i - maxJump - 1 >= 0 && dp[i - maxJump - 1]) {
                reachableInWindow--;
            }
            dp[i] = reachableInWindow > 0 && s.charAt(i) == '0';
        }

        return dp[n - 1];
    }
}
