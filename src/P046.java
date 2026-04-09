import java.util.ArrayList;

public class P046 {
    public static void main(String[] args) {
        long cnt = 1;

        // Initialize prime list with the first prime number 2
        ArrayList<Long> primes = new ArrayList<>();
        primes.add(2L);

        // Main loop to find the smallest odd composite number that cannot be written as
        // a prime + 2 * square
        while (true) {
            if (isComposite(cnt)) {
                boolean found = false;

                // Try to write the number as a prime + 2 * square
                for (long prime : primes) {
                    if (prime >= cnt)
                        break; // No need to check larger primes

                    if (canBeWrittenAs(cnt, prime)) {
                        found = true;
                        break; // Continue with the next number if it works
                    }
                }

                if (!found) {
                    // We found the number that cannot be written in the form
                    break;
                }
            }

            // Check if the next number is prime and add it to the list
            if (isPrime(cnt)) {
                primes.add(cnt);
            }

            cnt += 2; // Only check odd numbers
        }

        System.out.println(cnt); // 5777

    }

    // Check if a number is composite (not prime and greater than 1)
    private static boolean isComposite(long n) {
        return n > 1 && !isPrime(n);
    }

    private static boolean canBeWrittenAs(long n, long prime) {
        int counter = 1;
        long compositeNumber;
        while (true) {
            compositeNumber = prime + 2 * counter * counter;
            if (compositeNumber == n) {
                return true;
            } else if (compositeNumber > n) {
                return false;
            }
            counter++;
        }
    }

    private static boolean isPrime(long n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        long limit = (long) Math.sqrt(n);
        for (long i = 5; i <= limit; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }
}
