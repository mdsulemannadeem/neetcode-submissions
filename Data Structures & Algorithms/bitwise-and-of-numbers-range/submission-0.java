class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        
        // Find the common binary prefix by right-shifting until both numbers match
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        
        // Shift back to the left to restore the prefix's original bit positions
        return left << shift;
    }
}
