class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0; // Furthest index reachable with current number of jumps
        int maxReach = 0;   // Furthest index reachable with one additional jump

        // Stop at nums.length - 1 because once we reach the last index, we don't need to jump again
        for (int i = 0; i < nums.length - 1; i++) {
            // Keep scanning within the current window to find the best next launchpad
            maxReach = Math.max(maxReach, i + nums[i]);

            // We hit the boundary of our current jump; we are forced to take another jump
            if (i == currentEnd) {
                jumps++;
                currentEnd = maxReach;

                // Optional early exit if the new window already covers the end
                if (currentEnd >= nums.length - 1) break;
            }
        }

        return jumps;
    }
}
