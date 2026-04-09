public class P036 {
    public static void main(String[] args) {
        int limit = 1_000_000;

        long sum = 0;
        for (int i = 1; i < limit; i++) {
            if (isPalindromicInBases10(i) && isPalindromicInBases2(i)) {
                sum += i;
            }
        }

        System.out.println(sum); // 872187
    }

    private static boolean isPalindromicInBases2(int n) {
        String binaryString = Integer.toBinaryString(n);

        int length = binaryString.length();
        for (int i = 0; i < length / 2; i++) {
            if (binaryString.charAt(i) != binaryString.charAt(length - i - 1)) {
                return false;
            }
        }

        return true;

        /*
         * Would be good too, and even more efficient by avoiding string conversion:
         * 
         * 
         * int reversed = 0, original = n;
         * 
         * // Reverse the binary representation
         * while (n > 0) {
         * reversed = (reversed << 1) | (n & 1); // Shift reversed left and add the
         * least significant bit of n
         * n >>= 1; // Shift n right to process the next bit
         * }
         * 
         * // Check if the reversed binary equals the original number
         * return original == reversed;
         */
    }

    private static boolean isPalindromicInBases10(int n) {
        // Negative numbers are not palindromes
        if (n < 0) {
            return false;
        }

        // Store the original number
        int original = n;
        int reversed = 0;

        // Reverse the number
        while (n > 0) {
            // Extract the last digit
            int lastDigit = n % 10;

            // Add the digit to the reversed number
            reversed = reversed * 10 + lastDigit;

            // Remove the last digit
            n /= 10;
        }

        // Check if the reversed number is equal to the original number
        return original == reversed;
    }
}
