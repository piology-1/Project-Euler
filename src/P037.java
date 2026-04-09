public class P037 {
    public static void main(String[] args) {
        // System.out.println(isTruncatablePrime(3797));

        int truncatablePrimeCnt = 0;
        int sum = 0;

        // Start checking from 10
        int number = 10;
        while (truncatablePrimeCnt != 11) {
            if (isTruncatablePrime(number)) {
                sum += number;
                truncatablePrimeCnt++;
            }

            number++;
        }

        System.out.println(sum); // 748317
    }

    private static boolean isTruncatablePrime(int n) {
        // A truncatable prime must itself be prime
        if (!isPrime(n))
            return false;

        // Check truncation from right to left
        int temp = n;
        while (temp > 0) {
            if (!isPrime(temp)) {
                return false;
            }
            // Remove the last digit
            temp /= 10;
        }

        // Check truncation from left to right
        int divisor = (int) Math.pow(10, String.valueOf(n).length() - 1);
        temp = n;
        while (divisor > 1) {
            // Remove the first digit
            temp %= divisor;

            if (!isPrime(temp)) {
                return false;
            }

            // Since we removed the first digit, reduce the divisor by one power of ten as
            // well
            divisor /= 10;
        }

        return true;
    }

    private static boolean isPrime(int n) {
        // Numbers less than 2 are not prime
        if (n < 2) {
            return false;
        }

        // 2 and 3 are prime numbers
        if (n < 4) {
            return true;
        }

        // Eliminate even numbers
        if (n % 2 == 0) {
            return false;
        }

        // Check divisibility for odd numbers up to sqrt(n)
        int max = (int) Math.sqrt(n);
        for (int i = 3; i <= max; i += 2) {
            if (n % i == 0)
                return false;
        }

        return true;
    }
}
