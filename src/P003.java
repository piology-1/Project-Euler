public class P003 {
    public static void main(String[] args) {
        // int number = 13195;
        long number = 600851475143L;

        int maxPrimeDivisior = 1;

        /*
         * This loop iterates over odd numbers starting from 3 to find the largest prime
         * factor of a given number.
         * 
         * The reason for starting at 3 is that 2 is the only even prime number, and we
         * have already handled it separately
         * before this loop. Since no even number (other than 2) can be prime, we skip
         * all even numbers and increment the
         * counter by 2 to only check odd numbers.
         * 
         * The loop continues as long as i * i <= number. This is because a factor pair
         * (p, q) of a number n
         * must have one factor that is less than or equal to the square root of n and
         * the other factor greater than or equal to the square root of n.
         * If we find no divisors up to the square root, it means that the number itself
         * must be prime,
         * because any larger factor would have already been found as the corresponding
         * pair with a smaller factor.
         * Therefore, by checking only up to the square root, we ensure that we capture
         * all possible prime factors of the number.
         * 
         * Inside the loop, we first check if 'i' is a prime number using the
         * isPrimeNumber function. If 'i' is prime and divides
         * the number evenly (i.e., number % i == 0), it is a valid prime factor. We
         * then check if this factor is the largest one found
         * so far. If it is, we update the maxPrimeDivisior variable.
         * 
         * This method is optimized by skipping even numbers, reducing the number of
         * checks, and only considering prime numbers as factors.
         */
        // int sqrtRoot = (int) Math.sqrt(number);
        // for (long i = 3; i <= sqrtRoot; i += 2) {
        for (long i = 3; i * i <= number; i += 2) {
            if (isPrimeNumber(i) && number % i == 0) {
                if (i > maxPrimeDivisior) {
                    maxPrimeDivisior = (int) i;
                }
            }
        }

        System.out.println(maxPrimeDivisior); // 6857
    }

    private static boolean isPrimeNumber(long n) {
        if (n <= 1) {
            return false; // 0 and 1 are not prime
        }
        if (n == 2 || n == 3) {
            return true; // 2 and 3 are prime numbers
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false; // Eliminate multiples of 2 and 3
        }
        // Check divisibility from 5 to sqrt(n), skipping even numbers
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
