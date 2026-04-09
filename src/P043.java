public class P043 {
    public static void main(String[] args) {
        permuteAll("", "0123456789");

        System.out.println(sum); // 16695334890
    }

    // Variable to hold the sum of all valid pandigital numbers
    private static long sum = 0;

    private static void permuteAll(String prefix, String remainder) {
        // Skip any permutations where the number starts with 0 (not a valid 10-digit
        // number)
        if (prefix.equals("0")) {
            return;
        }

        // Base case: Permutation is found when no characters remain
        if (remainder.length() == 0) {
            long number = Long.parseLong(prefix);

            // Check if the number satisfies the substring divisibility condition
            if (hasSubStringDivisibility(prefix)) {
                sum += number;
            }

            return;
        }

        // Try every digit from the remainder
        for (int i = 0; i < remainder.length(); i++) {
            // Add the next character to the prefix
            String newPrefix = prefix + remainder.charAt(i);

            // Remove the current tried character from the remainder
            // This keeps all characters from 0 to i, plus all characters from i+1 to the
            // end (i.e., remove the character at position i)
            String newRemainder = remainder.substring(0, i) + remainder.substring(i + 1);

            // Recursively call for the next character in the permutation
            permuteAll(newPrefix, newRemainder);
        }
    }

    private static boolean hasSubStringDivisibility(String number) {
        // Ensure the number is exactly 10 digits long
        if (number.length() != 10) {
            throw new IllegalArgumentException("Number" + number + "must consist of 10 digits");
        }

        // Divisors for checking substring divisibility
        int[] divisors = new int[] { 2, 3, 5, 7, 11, 13, 17 };

        // Check divisibility for the corresponding 3-digit substrings
        for (int i = 0; i < divisors.length; i++) {
            // Extract a 3-digit substring (endIndex exklusiv; startIndex inclusive)
            int subNumber = Integer.parseInt(number.substring(i + 1, i + 4));

            // If the substring is not divisible by the corresponding divisor, return false
            if (subNumber % divisors[i] != 0) {
                return false;
            }
        }

        // If all substrings passed the divisibility checks, return true
        return true;
    }
}
