import java.util.HashSet;
import java.util.Set;

public class P047 {
    public static void main(String[] args) {
        // Number of consecutive numbers to find (2, 3, 4)
        int size = 4;
        int[] numbs = new int[size];

        // Start searching from n = 1
        for (int n = 1; true; n++) {
            // Fill the array `numbs` with the current number `n` and its consecutive
            // numbers
            for (int i = 0; i < numbs.length; i++) {
                // e.g., numbs[0] = n, numbs[1] = n+1, etc.
                numbs[i] = n + i;
            }

            // Check if all numbers in the array have `size` distinct prime factors
            if (haveDistinctPrimeFactors(numbs)) {
                break;
            }
        }

        System.out.println(numbs[0]); // 134043
    }

    private static boolean haveDistinctPrimeFactors(int[] numbs) {
        // Number of factors corresponds to the number of numbers stored in the numbs
        // array
        int factorsCount = numbs.length;

        for (int numb : numbs) {
            Set<Integer> primeFactors = getDistinctPrimeFactors(numb);

            // If the number of prime factors is not equal to the required count, return
            // false
            if (primeFactors.size() != factorsCount) {
                return false;
            }
        }

        // If all numbers in the array satisfy the condition, return true
        return true;
    }

    private static Set<Integer> getDistinctPrimeFactors(int n) {
        Set<Integer> primeFactors = new HashSet<>();
        int factor = 2;

        // Divide the number by 2 as many times as possible
        while (n % factor == 0) {
            // Add 2 as a prime factor
            primeFactors.add(factor);
            n /= factor;
        }

        // Test for odd factors starting from 3
        factor = 3;

        // Only check up to sqrt(n)
        while (factor * factor <= n) {
            while (n % factor == 0) {
                // Add the odd factor to the set
                primeFactors.add(factor);
                n /= factor;
            }

            // Move to the next odd number
            factor += 2;
        }

        // If n is greater than 1, it must be a prime factor greater than sqrt(n)
        if (n > 1) {
            primeFactors.add(n);
        }

        return primeFactors;
    }
}
