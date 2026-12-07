class Solution {
    public int[] plusOne(int[] digits) {
        // Traverse from the last digit to the first
        for (int i = digits.length - 1; i >= 0; i--) {
            // If the digit is less than 9, just increment and return immediately
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            // If the digit is 9, it becomes 0 and the carry moves left
            digits[i] = 0;
        }

        // If all digits were 9 (e.g., [9, 9, 9] -> [0, 0, 0]),
        // we need a new array with a leading 1: [1, 0, 0, 0]
        int[] res = new int[digits.length + 1];
        res[0] = 1;
        return res;
    }
}
