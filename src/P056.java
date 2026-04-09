import java.math.BigInteger;

public class P056 {
    public static void main(String[] args) {
        long maxSumOfDigits = 0;
        for (int a = 1; a < 100; a++) {
            for (int b = 1; b < 100; b++) {
                // Calculate the power of a raised to b using a custom BigInteger method
                // Alternatively, you could also use:
                // BigInteger power = new BigInteger(String.valueOf(a)).pow(b);
                BigInteger power = bigIntPower(a, b);

                // Update the maximum sum of digits using Math.max
                maxSumOfDigits = Math.max(calcSumOfDigits(power.toString()), maxSumOfDigits);
            }
        }

        System.out.println(maxSumOfDigits); // 972
    }

    private static long calcSumOfDigits(String number) {
        long sum = 0;

        // Iterate over each character in the string, convert it to a number, and add to
        // the sum
        for (int i = 0; i < number.length(); i++) {
            // sum += Long.parseLong("" + number.charAt(i));
            sum += Character.getNumericValue(number.charAt(i));
        }

        return sum;
    }

    private static BigInteger bigIntPower(int a, int b) {
        BigInteger retVal = BigInteger.ONE;

        // Convert a to BigInteger
        BigInteger bigIntA = new BigInteger(String.valueOf(a));

        // Multiply a by itself b times to get the result of a^b
        for (int j = 0; j < b; j++) {
            retVal = retVal.multiply(bigIntA);
        }

        return retVal;
    }
}
