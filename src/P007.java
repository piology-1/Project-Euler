public class P007 {
    public static void main(String[] args) {

        int primeCnt = 0;
        long numCnt = 2;

        while (true) {
            if (isPrimeNumber(numCnt)) {
                primeCnt++;
            }

            if (primeCnt == 10_001) {
                break;
            }

            numCnt++;
        }

        System.out.println("The 10.001st prime number is: " + numCnt); // 104743
    }

    private static boolean isPrimeNumber(long n) {
        // 0 and 1 are not prime
        if (n <= 1)
            return false;

        // 2 and 3 are prime numbers
        if (n <= 3)
            return true;

        // Eliminate multiples of 2 and 3
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        // Check divisibility from 5 to sqrt(n), skipping even numbers and multiples of
        // 3
        long limit = (long) Math.sqrt(n);
        for (long i = 5; i <= limit; i += 6) {
            // Only check numbers of the form 6k ± 1 (i and i + 2)
            // since all primes > 3 must follow this pattern
            if (n % i == 0 || n % (i + 2) == 0) {
                // If divisible, n is not prime
                return false;
            }
        }

        return true;
    }
}
