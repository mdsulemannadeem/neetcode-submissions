class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int inc = 1; // Streak ending with an upward step (<)
        int dec = 1; // Streak ending with a downward step (>)
        int maxLen = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] < arr[i]) {
                inc = dec + 1;
                dec = 1;
            } else if (arr[i - 1] > arr[i]) {
                dec = inc + 1;
                inc = 1;
            } else {
                // Equal elements break turbulence completely
                inc = 1;
                dec = 1;
            }
            
            maxLen = Math.max(maxLen, Math.max(inc, dec));
        }

        return maxLen;
    }
}
