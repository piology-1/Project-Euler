public class P038 {
    public static void main(String[] args) {
        long maxConcatenated = 0;

        // Upper bound for numbers to test
        // Reason: For a number x > 9999 (5 digits or more), even the smallest
        // concatenated product (x * 1 and x * 2) will exceed 9 digits. Thus, we only
        // test numbers up to 9999 (4 digits maximum).
        int max = 9999;

        for (int i = 1; i <= max; i++) {
            StringBuilder sConcatenated = new StringBuilder();

            for (int j = 1; j <= 9; j++) {
                sConcatenated.append(i * j);

                // Exit if concatenated length exceeds 9
                if (sConcatenated.length() > 9) {
                    break;
                }

                // Check if it's a valid pandigital number
                if (sConcatenated.length() == 9 && is1to9Pandigital(sConcatenated.toString())) {
                    // Convert String into long
                    long concatenated = Long.parseLong(sConcatenated.toString());

                    // Check if the current number is greater than the max and update, if so
                    if (concatenated > maxConcatenated) {
                        maxConcatenated = concatenated;
                    }
                }
            }
        }

        System.out.println(maxConcatenated); // 932718654
    }

    private static boolean is1to9Pandigital(String number) {
        if (number.length() != 9) {
            return false;
        }

        // Create a boolean array to track the presence of each digit from 1-9
        boolean[] digitsSeen = new boolean[9];

        // Iterate through the digits in the number
        for (char ch : number.toCharArray()) {
            int digit = ch - '0'; // Convert char to integer

            // Check if the digit is in the valid range (1 to length)
            if (digit < 1 || digit > 9 || digitsSeen[digit - 1]) {
                return false; // Invalid digit or repeated digit found
            }
            digitsSeen[digit - 1] = true; // Mark this digit as seen
        }

        // If all digits from 1 to length have been seen exactly once, return true
        return true;
    }
}
