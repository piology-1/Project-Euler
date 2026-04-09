import java.util.Arrays;

public class P049 {
    public static void main(String[] args) {
        int sequence = 3;
        String allConcatenated = "";

        int cnt = 1000;
        while (cnt <= 9999) {
            // Array to store the sequence of numbers
            int[] numbs = new int[sequence];
            for (int i = 0; i < numbs.length; i++) {
                // Generate the sequence by adding 3330 to each term
                int numb = cnt + i * 3330;

                // If any number in the sequence is not prime, break the loop
                if (!isPrime(numb)) {
                    break;
                }

                // Add the number to the sequence
                numbs[i] = numb;
            }

            // Check if the sequence is valid:
            // 1. Ensure the sequence array is not filled with zeros (default case)
            // 2. Ensure all numbers in the sequence are permutations of one another
            if (!isAllZero(numbs) && arePermutations(numbs)) {
                for (int i = 0; i < numbs.length; i++) {
                    // Concatenate the numbers
                    allConcatenated += String.valueOf(numbs[i]);
                }
            }

            // Move to the next 4-digit number
            cnt++;
        }

        // Output the two results found:
        // 1. The first 12-digit number concatenated from the sequence (given in the
        // exercise)
        // 2. The next valid solution found
        System.out.println(allConcatenated.substring(0, 12)); // 148748178147
        System.out.println(allConcatenated.substring(12)); // 296962999629
    }

    private static boolean arePermutations(int[] numbs) {
        if (numbs.length == 0) {
            return false;
        }

        // Sort the digits of the first number to create a reference
        char[] refDigits = String.valueOf(numbs[0]).toCharArray();
        Arrays.sort(refDigits);

        // Compare the sorted digits of all other numbers with the reference
        for (int i = 0; i < numbs.length; i++) {
            char[] digits = String.valueOf(numbs[i]).toCharArray();
            Arrays.sort(digits);

            // If any number's digits don't match, return false
            if (!Arrays.equals(refDigits, digits)) {
                return false;
            }
        }

        // All numbers are permutations of each other (containing the same digits)
        return true;
    }

    private static boolean isAllZero(int[] array) {
        for (int num : array) {
            if (num != 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean isPrime(int n) {
        if (n < 2)
            return false;

        if (n < 4)
            return true;

        if (n % 2 == 0)
            return false;

        int max = (int) Math.sqrt(n);
        for (int i = 3; i <= max; i += 2) {
            if (n % i == 0)
                return false;
        }

        return true;
    }
}
