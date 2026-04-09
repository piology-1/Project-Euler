public class P034 {
    public static void main(String[] args) {
        /*
         * The factorial of 9 (9!) is the largest possible factorial for a single digit
         * (9! = 362880). For a number with n digits, the maximum possible sum of the
         * factorial of its digits is n * 9! (9! + 9! + 9! + ...).
         * Numbers with more than 7 digits cannot satisfy this condition, because even
         * the largest 7-digit factorial sum (7 * 9! = 2540160) is smaller than the
         * smallest 8-digit number (10000000).
         * Therefore, we only need to check numbers up to 2540160.
         */
        int limit = 2540160; // Upper limit is 7 * 9!

        long sum = 0;
        for (int i = 3; i <= limit; i++) {
            if (isEqualToFactorialDigits(i)) {
                sum += i;
            }
        }

        System.out.println(sum); // 40730
    }

    private static boolean isEqualToFactorialDigits(int n) {
        int tmpNumber = n;
        long digitSum = 0;
        while (tmpNumber > 0) {
            // Add the factorial of the last digit to the digitSum
            digitSum += factorial(tmpNumber % 10);

            // Remove the last digit from the temporary number
            tmpNumber /= 10;
        }

        // Check if the calculated sum is equal to the given number
        return digitSum == n;
    }

    private static long factorial(int n) {
        if (n < 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }
}
