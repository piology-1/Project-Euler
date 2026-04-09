import java.math.BigInteger;

public class P065 {
    public static void main(String[] args) {
        // Compute sum of digits for the 10th convergent (Example)
        exampleFromExercise();

        // Compute sum of digits for the 100th convergent (Project Euler Task)
        computeHundredthConvergent();

    }

    public static void computeHundredthConvergent() {
        int limit = 100;
        BigInteger[] eSequence = new BigInteger[limit - 1]; // Excludes the first term (2)

        // Generate the continued fraction sequence for e (excluding the first term 2)
        int k = 1;
        for (int i = 0; i < eSequence.length; i++) {
            // Every third position holds 2k
            if ((i + 2) % 3 == 0) {
                eSequence[i] = BigInteger.valueOf(2 * k);
                k++;
            } else {
                // All other values are 1
                eSequence[i] = BigInteger.ONE;
            }
        }

        // Compute the continued fraction from the innermost fraction outward
        BigInteger numerator = BigInteger.ONE;
        BigInteger denominator = eSequence[eSequence.length - 1]; // Start with the last term

        for (int i = eSequence.length - 2; i >= 0; i--) {
            BigInteger temp = numerator;
            numerator = denominator;
            denominator = eSequence[i].multiply(denominator).add(temp);
        }

        // Add the first term (2), which was omitted in eSequence
        numerator = numerator.add(BigInteger.TWO.multiply(denominator));

        // Compute the sum of the digits of the numerator
        int sum = 0;
        String numStr = numerator.toString();
        for (char digit : numStr.toCharArray()) {
            sum += Character.getNumericValue(digit);
        }

        System.out.println(sum); // 272
    }

    public static void exampleFromExercise() {
        int limit = 10;
        // Excluding the first 2 e=[2; ...] (Both, the first 2; and the squence after
        // that give the 10th convergent...)
        int[] eSequence = new int[limit - 1];

        // Add the first number to the seqeunce of e
        eSequence[0] = 1;

        // Start with i = 1, since the 0th number is already added
        int k = 1;
        for (int i = 1; i < eSequence.length; i++) {
            if ((i + 2) % 3 == 0) {
                eSequence[i] = 2 * k;
                k++;
            } else {
                eSequence[i] = 1;
            }
        }

        // Compute the continued fraction from the inside out
        // Initial fraction:
        int numerator = 1;
        int denominator = eSequence[eSequence.length - 1] + 0;

        // Start with i = 1, since i=0 is the initial case...
        for (int i = 1; i < eSequence.length; i++) {
            // Save the old values before updating
            int oldNumerator = numerator;
            int oldDenominator = denominator;

            // Update numerator and denominator using the recurrence formulas
            numerator = oldDenominator;
            denominator = eSequence[eSequence.length - i - 1] * oldDenominator + oldNumerator;
        }

        // Add the first term (2), which was omitted in eSequence
        numerator = numerator + 2 * denominator;

        // Sum the digits of the numerator
        int sum = 0;
        int n = numerator;
        while (n > 0) {
            sum += n % 10; // Add the last digit
            n /= 10; // Remove the last digit
        }

        System.out.println(sum); // 17
    }
}
