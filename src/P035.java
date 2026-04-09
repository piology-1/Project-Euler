public class P035 {
    public static void main(String[] args) {
        int limit = 1_000_000;
        int cnt = 0;

        for (int i = 2; i < limit; i++) {
            if (isCircularPrime(i)) {
                cnt++;
            }
        }

        System.out.println(cnt); // 55
    }

    private static boolean isCircularPrime(int n) {
        // The number itself must be prime
        if (!isPrime(n))
            return false;

        // Generate all rotations of the number
        int rotatedNumber = n;
        int numDigits = String.valueOf(n).length();

        // Check all rotations
        for (int i = 0; i < numDigits - 1; i++) {
            rotatedNumber = circularRotation(rotatedNumber, numDigits);
            if (!isPrime(rotatedNumber)) {
                return false; // A rotation is not prime
            }
        }

        // All rotations are prime
        return true;
    }

    private static int circularRotation(int n, int numDigits) {
        int powTen = (int) Math.pow(10, numDigits - 1);
        int firstDigit = n / powTen; // Extract the first digit
        return (n % powTen) * 10 + firstDigit; // Append the first digit to the end
    }

    private static boolean isPrime(int n) {
        if (n < 2)
            return false;

        if (n == 2 || n == 3)
            return true;

        // Eliminate even numbers greater than 2
        if (n % 2 == 0)
            return false;

        // Check divisors up to the square root of n
        int max = (int) Math.sqrt(n);
        for (int i = 3; i <= max; i += 2) {
            if (n % i == 0)
                return false;
        }

        return true;
    }
}
