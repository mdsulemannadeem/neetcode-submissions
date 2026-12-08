class Solution {
    public boolean checkValidString(String s) {
        int minOpen = 0; // Minimum possible unmatched '('
        int maxOpen = 0; // Maximum possible unmatched '('

        for (char c : s.toCharArray()) {
            if (c == '(') {
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else { // c == '*'
                minOpen--; // Treat '*' as ')'
                maxOpen++; // Treat '*' as '('
            }

            // Too many closing parentheses; no combination of '*' can fix this
            if (maxOpen < 0) {
                return false;
            }

            // Unmatched open count cannot drop below 0 (treat excess '*' as empty string)
            if (minOpen < 0) {
                minOpen = 0;
            }
        }

        // Valid if we can end with zero unmatched '('
        return minOpen == 0;
    }
}
