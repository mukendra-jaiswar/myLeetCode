
class Solution {
    public int findNthDigit(int n) {

        // Number of digits in the current group
        long digits = 1;

        // First number in the current group
        long start = 1;

        // Total numbers in the current group
        long count = 9;

        // Skip groups until we find the required group
        while (n > digits * count) {

            n -= digits * count;

            digits++;

            start *= 10;

            count *= 10;
        }

        // Find the number containing the required digit
        long number = start + (n - 1) / digits;

        // Find the digit's index inside that number
        int index = (int) ((n - 1) % digits);

        // Convert number into string
        String str = String.valueOf(number);

        // Return the required digit
        return str.charAt(index) - '0';
    }
}
