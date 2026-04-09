import java.util.ArrayList;

public class P050 {
    public static void main(String[] args) {
        int limit = 1_000_000;
        ArrayList<Integer> primesBelowX = primesBelowX(limit);

        int maxSum = 0;
        int maxLength = 0;
        for (int i = 0; i < primesBelowX.size(); i++) {
            int sum = primesBelowX.get(i);
            for (int j = i + 1; j < primesBelowX.size(); j++) {
                sum += primesBelowX.get(j);

                if (sum > limit) {
                    // Break out of inner loop
                    break;
                }

                int length = j - i;

                // Check whether it is a prime number and whether it is longer than the previous
                // sum
                if (isPrime(sum) && length > maxLength) {
                    maxSum = sum;
                    maxLength = length;
                }
            }
        }

        System.out.println(maxLength); // 542
        System.out.println(maxSum); // 997651
    }

    private static ArrayList<Integer> primesBelowX(int limit) {
        ArrayList<Integer> primes = new ArrayList<>();

        for (int i = 1; i < limit; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }

        return primes;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        int limit = (int) Math.sqrt(n);
        for (int i = 5; i <= limit; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }
}
