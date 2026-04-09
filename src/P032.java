import java.util.HashSet;

public class P032 {
    public static void main(String[] args) {
        long max = 9999;

        HashSet<Long> products = new HashSet<>();

        // Loop through all multiplicands and multipliers
        for (int multiplicand = 1; multiplicand <= max; multiplicand++) {
            for (int multiplier = 1; multiplier <= max; multiplier++) {
                long product = multiplicand * multiplier;

                // Avoid rechecking the same product
                if (products.contains(product)) {
                    // Start with next iteration
                    continue;
                }

                // Concatenate multiplicand, multiplier, and product into a single string
                String concatenated = "" + multiplicand + multiplier + product;

                // Check whether the number is a 1-to-9-pandigital
                if (concatenated.length() == 9 && isPandigital(concatenated)) {
                    // Add the product to the set to avoid counting it multiple times
                    products.add(product);
                }
            }
        }

        long sum = 0;
        for (Long product : products) {
            sum += product;
        }
        System.out.println(sum); // 45228
    }

    private static boolean isPandigital(String number) {
        int length = number.length();

        // Create a boolean array to track the presence of each digit from 1 to length
        boolean[] digitsSeen = new boolean[length];

        // Iterate through the digits in the number
        for (char ch : number.toCharArray()) {
            int digit = ch - '0'; // Convert char to integer

            // Check if the digit is in the valid range (1 to length)
            if (digit < 1 || digit > length || digitsSeen[digit - 1]) {
                return false; // Invalid digit or repeated digit found
            }
            digitsSeen[digit - 1] = true; // Mark this digit as seen
        }

        // If all digits from 1 to length have been seen exactly once, return true
        return true;
    }
}
