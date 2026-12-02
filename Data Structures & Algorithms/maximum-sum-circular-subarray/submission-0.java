class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum = 0;
        
        int currentMax = 0;
        int maxSum = nums[0];
        
        int currentMin = 0;
        int minSum = nums[0];

        for (int num : nums) {
            totalSum += num;

            // Standard Kadane's for maximum subarray
            currentMax = Math.max(num, currentMax + num);
            maxSum = Math.max(maxSum, currentMax);

            // Inverted Kadane's for minimum subarray
            currentMin = Math.min(num, currentMin + num);
            minSum = Math.min(minSum, currentMin);
        }

        // Edge case: If all numbers are negative, totalSum == minSum.
        // Subtracting them would return 0 (an empty subarray), which isn't allowed.
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}
