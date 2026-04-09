import java.math.BigInteger;

public class P057 {
    public static void main(String[] args) {
        // Test cases to verify calculations
        System.out.println("++++++ Tests ++++++");
        System.out.println(approximateSqrt2(3)); // 1.4166666666666667

        int[] fraction8th = calculateFractionForSqrt2(8);
        System.out.println(fraction8th[0]); // 1393
        System.out.println(fraction8th[1]); // 985
        System.out.println("");

        System.out.println("++++++ Actiual solution ++++++");

        // Counter for cases where numerator has more digits than denominator
        int cnt = 0;

        // Loop through the first 1000 expansions of sqrt(2)
        for (int i = 1; i <= 1000; i++) {
            // Get the numerator and denominator of the i-th expansion as strings
            String[] fraction = bigIntcalculateFractionForSqrt2(i);
            String numerator = fraction[0];
            String denominator = fraction[1];

            // Check if the numerator has more digits than the denominator
            if (numerator.length() > denominator.length()) {
                cnt++;
            }
        }

        System.out.println(cnt); // 153
    }

    private static String[] bigIntcalculateFractionForSqrt2(int iterations) {
        // Initial fraction:
        BigInteger numerator = BigInteger.ONE;
        BigInteger denominator = BigInteger.TWO.add(BigInteger.ZERO);

        for (int i = 1; i < iterations; i++) {
            BigInteger oldNumerator = numerator;
            BigInteger oldDenominator = denominator;

            numerator = oldDenominator;
            denominator = oldDenominator.multiply(BigInteger.TWO).add(oldNumerator);
        }

        // Add "1 +"
        numerator = numerator.add(denominator);

        // Return numerator and denominator as strings for easy comparison of lengths
        return new String[] { numerator.toString(), denominator.toString() };
    }

    private static int[] calculateFractionForSqrt2(int iterations) {
        // Initial fraction: numerator = 1, denominator = 2 + 0
        int numerator = 1;
        int denominator = 2 + 0;

        /*
         * The calculation is based on the continued fraction representation of sqrt(2):
         * sqrt(2) = 1 + 1 / (2 + 1 / (2 + 1 / ...))
         * 
         * To calculate the numerator and denominator iteratively, we start with the
         * innermost fraction and build outward.
         * 
         * The recurrence relation is derived as follows:
         * 
         * Let the current fraction be 1 / (2 + n/d), where:
         * - n = oldNumerator
         * - d = oldDenominator
         * 
         * Step 1: Combine terms under a common denominator:
         * 1 / (2 + n/d) = 1 / ((2*d)/d + n/d) = 1 / ((2 * d + n) / d)
         * 
         * Step 2: Invert the fraction:
         * = d / (2 * d + n)
         * 
         * From this, we can derive the recurrence formulas:
         * newNumerator = oldDenominator (d)
         * newDenominator = 2 * oldDenominator + oldNumerator (2 * d + n)
         */

        // Iteratively calculate the numerator and denominator
        for (int i = 1; i < iterations; i++) {
            // Save the old values before updating
            int oldNumerator = numerator;
            int oldDenominator = denominator;

            // Update numerator and denominator using the recurrence formulas
            numerator = oldDenominator;
            denominator = 2 * oldDenominator + oldNumerator;
        }

        // Add "1 +" to the fraction (at the end)
        numerator += denominator;

        // Return numerator and denominator
        return new int[] { numerator, denominator };
    }

    private static double approximateSqrt2(int iterations) {
        double result = 0;

        // Calculate the continued fraction value from the innermost term outward
        for (int i = 0; i < iterations; i++) {
            result = 1.0 / (2 + result);
        }

        // Add "1 +" to the result
        return 1 + result;
    }
}
