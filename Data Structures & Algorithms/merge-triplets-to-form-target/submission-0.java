class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean found0 = false, found1 = false, found2 = false;

        for (int[] t : triplets) {
            // Skip any triplet that has a value exceeding the target at any index
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) {
                continue;
            }

            // Check if this valid triplet contributes a required target value
            if (t[0] == target[0]) found0 = true;
            if (t[1] == target[1]) found1 = true;
            if (t[2] == target[2]) found2 = true;

            // Early exit if all three target values are matched
            if (found0 && found1 && found2) {
                return true;
            }
        }

        return false;
    }
}
