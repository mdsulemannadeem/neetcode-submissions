class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        char[] res = new char[Math.max(i, j) + 2];
        int k = res.length - 1;

        while (i >= 0 || j >= 0 || carry != 0) {
            int bitA = (i >= 0) ? (a.charAt(i--) & 1) : 0;
            int bitB = (j >= 0) ? (b.charAt(j--) & 1) : 0;

            // Full-adder sum: A ^ B ^ carry
            int sumBit = bitA ^ bitB ^ carry;

            // Full-adder carry-out: (A & B) | (carry & (A ^ B))
            carry = (bitA & bitB) | (carry & (bitA ^ bitB));

            // Convert 0/1 to '0'/'1' using bitwise OR with ASCII 48 (0x30)
            res[k--] = (char) (sumBit | '0');
        }

        return new String(res, k + 1, res.length - 1 - k);
    }
}
