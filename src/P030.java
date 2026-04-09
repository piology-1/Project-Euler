public class P030 {
    private static final int power = 5;

    public static void main(String[] args) {
        // Starting point, since 1 is excluded
        int low = 2;
        int high = calculateHighLimit(power);

        long sum = 0;
        for (int i = low; i <= high; i++) {
            if (sumOfXPowersOfTheirDigits(i) == i) {
                sum += i;
            }
        }

        System.out.println(sum); // 443839
    }

    private static long sumOfXPowersOfTheirDigits(int n) {
        long retVal = 0;
        while (n > 0) {
            // Add the 5th power of the last digit to the sum
            retVal += Math.pow((n % 10), power);

            // Remove the last digit
            n /= 10;
        }

        return retVal;
    }

    private static int calculateHighLimit(int power) {
        // Maximum value for a single digit raised to the power: 9^power
        int maxDigitPower = (int) Math.pow(9, power);
        int digits = 1;

        // Increment the number of digits while the maximum possible sum of powers
        // is greater than or equal to the smallest number with that many digits.
        while (digits * maxDigitPower >= Math.pow(10, digits - 1)) {
            digits++;
        }

        // Return the maximum sum possible with the identified number of digits.
        return digits * maxDigitPower;
    }
}
