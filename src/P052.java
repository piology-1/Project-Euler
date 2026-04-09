import java.util.Arrays;

public class P052 {
    public static void main(String[] args) {
        int x = 1;

        // Outer loop to increment x until we find the solution (label with 'outerLoop')
        outerLoop: for (x = 1; true; x++) {

            // Check if 2x, 3x, 4x, 5x, and 6x contain the same digits as x
            for (int i = 2; i < 7; i++) {
                if (!haveSameDigits(x, i * x))
                    // If any multiple does not have the same digits, skip to the next x
                    continue outerLoop;
            }

            // If all multiples have the same digits, exit the loop (inner loop completed)
            break;
        }

        System.out.println(x); // 142857
    }

    private static boolean haveSameDigits(int x, int multipleOfX) {
        // Convert the integers to character arrays of their digits
        char[] xDigits = String.valueOf(x).toCharArray();
        char[] multipleDigits = String.valueOf(multipleOfX).toCharArray();

        // If the lengths are not equal, the numbers cannot have the same digits
        if (xDigits.length != multipleDigits.length) {
            return false;
        }

        // Sort both digit arrays
        Arrays.sort(xDigits);
        Arrays.sort(multipleDigits);

        // Check if the sorted arrays are equal
        return Arrays.equals(xDigits, multipleDigits);

        /*
         * int xDigitCount = String.valueOf(x).length();
         * int xMultipleDigitCount = String.valueOf(multipleOfX).length();
         * 
         * if (xDigitCount != xMultipleDigitCount)
         * return false;
         * 
         * if (x < 10) {
         * return x == multipleOfX;
         * }
         * 
         * int[] refDigits = new int[xDigitCount];
         * int cnt = 0;
         * while (x > 0) {
         * refDigits[cnt] = x % 10;
         * x /= 10;
         * cnt++;
         * }
         * Arrays.sort(refDigits);
         * 
         * int[] digits = new int[xMultipleDigitCount];
         * cnt = 0;
         * while (multipleOfX > 0) {
         * digits[cnt] = multipleOfX % 10;
         * multipleOfX /= 10;
         * cnt++;
         * }
         * Arrays.sort(digits);
         * 
         * return Arrays.equals(refDigits, digits);
         */
    }
}
