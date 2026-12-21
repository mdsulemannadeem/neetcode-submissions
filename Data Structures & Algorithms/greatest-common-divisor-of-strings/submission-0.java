class Solution {
    public String gcdOfStrings(String str1, String str2) {
        // 1. Verify if a common repeating base pattern exists
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        // 2. Find the GCD of the two string lengths
        int gcdLength = gcd(str1.length(), str2.length());

        // 3. Return the prefix of that exact length
        return str1.substring(0, gcdLength);
    }

    // Euclidean algorithm to compute GCD
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
