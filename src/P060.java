import java.util.ArrayList;
import java.util.List;

public class P060 {
    public static void main(String[] args) {
        // The size of the set (number of primes we are looking for)
        int size = 5;
        List<Integer> primes = generatePrimes(10000);
        int sum = findPrimeSet(new ArrayList<>(), primes, size, 0);

        System.out.println(sum); // 26033
    }

    private static int findPrimeSet(List<Integer> currentSet, List<Integer> primes, int n, int start) {
        // Base case: If we have found `n` primes, return their sum
        if (currentSet.size() == n) {
            return currentSet.stream().mapToInt(Integer::intValue).sum();
        }

        // Track the smallest sum found during the recursion
        int minSum = Integer.MAX_VALUE;
        for (int i = start; i < primes.size(); i++) {
            int prime = primes.get(i);

            // Check if adding this prime to the set keeps it valid
            if (isValidPrimeSet(currentSet, prime)) {
                currentSet.add(prime);

                // Recursively continue building the set
                minSum = Math.min(minSum, findPrimeSet(currentSet, primes, n, i + 1));

                // Backtrack (remove the last prime)
                currentSet.remove(currentSet.size() - 1);
            }
        }
        return minSum;
    }

    private static boolean isValidPrimeSet(List<Integer> set, int prime) {
        // For every prime already in the set, check if concatenating both ways results
        // in primes
        for (int p : set) {
            if (!isPrime(concatenate(p, prime)) || !isPrime(concatenate(prime, p))) {
                // If any concatenation fails, the set is invalid
                return false;
            }
        }

        // All concatenations are valid
        return true;
    }

    private static int concatenate(int a, int b) {
        return Integer.parseInt(a + "" + b);
    }

    // Generates a list of primes up to a given limit using the Sieve of
    // Eratosthenes.
    private static List<Integer> generatePrimes(int limit) {
        // Array to mark whether a number is prime
        boolean[] isPrime = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) {
            // Assume all numbers are prime initially
            isPrime[i] = true;
        }

        // Sieve of Eratosthenes: Mark non-primes as false
        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Collect all primes into a list
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= limit; i++) {
            if (isPrime[i]) {
                primes.add(i);
            }
        }
        return primes;
    }

    private static boolean isPrime(int n) {
        if (n < 2)
            return false;

        if (n < 4)
            return true;

        if (n % 2 == 0)
            return false;

        int max = (int) Math.sqrt(n);
        for (int i = 3; i <= max; i += 2) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    // public static void main(String[] args) {
    // int size = 4;

    // int sum = 0;
    // for (int num = 1; true; num++) {

    // int[] primes = new int[size];

    // for (int i = 0; i < size; i++) {
    // // For the first entry, get the next prime from the current counter
    // if (i == 0)
    // primes[i] = getNextPrime(num + i);
    // // For any other entry, use the last added prime as the start value to avoid
    // // multiple same primes
    // else {
    // primes[i] = getNextPrime(primes[i - 1]);
    // }
    // }

    // if (haveConcatenateProperty(primes)) {
    // // If all the primes have the specia concatenation property, calculate the
    // sum
    // // of all of them and exit the loop
    // for (int i = 0; i < primes.length; i++) {
    // sum += primes[i];
    // }
    // break;
    // }
    // }

    // System.out.println(sum); // 26033
    // }

    // private static boolean haveConcatenateProperty(int[] primes) {
    // // There are primes.lengthC2 * 2 - means primes.length over 2 multiplied with
    // 2
    // // possible ways to concatenate the primes in the array and we need to check
    // all
    // // of them

    // for (int i = 0; i < primes.length; i++) { // i < primes.length -1 due to last
    // number check???
    // for (int j = i + 1; j < primes.length; j++) {
    // String first = String.valueOf(primes[i]);
    // String second = String.valueOf(primes[j]);
    // String concatenated = first + second;
    // String concatenatedReversed = second + first;

    // System.out.println(concatenated);
    // System.out.println(concatenatedReversed);

    // // If any combination is not a prime, return false
    // if (!isPrime(Integer.parseInt(concatenated)) ||
    // !isPrime(Integer.parseInt(concatenatedReversed)))
    // return false;
    // }
    // }

    // // All combinations has been prime --> return true
    // return true;

    // // int combinations = 2 * nCr(primes.length, 2); // For 4 numbers it should
    // be
    // // 12
    // // for (int i = 0; i < combinations;) {
    // // for (int j = 0; j < primes.length; j++) {
    // // String concatenated = String.valueOf(primes[j]) +
    // String.valueOf(primes[j]);
    // // }

    // // }
    // }

    // private static int getNextPrime(int num) {
    // for (int i = num + 1; true; i++) {
    // if (isPrime(i)) {
    // return i;
    // }
    // }
    // }

}
