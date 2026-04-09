
public class P069 {
    public static void main(String[] args) {
        int limit = 1_000_000;
        int[] phis = phiFunction(limit);

        int maxN = 0;
        double maxRatio = 0.0;

        // Iterate through all phi(n) and find the max ratio n/phi(n)
        for (int n = 2; n <= limit; n++) {
            double ratio = (double) n / phis[n];

            if (ratio > maxRatio) {
                maxRatio = ratio;
                maxN = n;
            }
        }

        System.out.println(maxRatio); // 5.539388020833333
        System.out.println(maxN); // 510510
    }

    private static int[] phiFunction(int limit) {
        // Compute Euler's Totient function for all numbers up to the limit using a
        // sieve
        int[] phi = new int[limit + 1];
        for (int i = 1; i <= limit; i++) {
            phi[i] = i; // Initialize phi[i] with i
        }

        // Sieve to compute phi values
        for (int i = 2; i <= limit; i++) {
            if (phi[i] == i) { // i is prime

                // Update all multiples of i by applying the formula to adjust phi(j) for each
                // multiple of i
                for (int j = i; j <= limit; j += i) {
                    // The formula for the Euler's Totient function when a number j is divisible by
                    // a prime i:
                    // phi(j) = phi(j) * (i - 1) / i
                    // This adjusts phi(j) because we are eliminating numbers that are divisible by
                    // i (non-coprime numbers).

                    // Here's a breakdown of the formula:
                    // - phi(j) starts as j (initially set in the array)
                    // - We divide phi[j] by i (because j is divisible by the prime i)
                    // - We multiply by (i - 1) to account for the reduction of numbers that are
                    // divisible by i.
                    // This step ensures that phi(j) correctly reflects the number of integers less
                    // than j that are coprime with j.

                    phi[j] = phi[j] / i * (i - 1);
                }
            }
        }

        return phi;
    }

    // Euklid Algo to determine the greatest common divisor (GCD)
    private static int gcd(int i, int n) {
        int a = i, b = n;

        // If a < b, switch (Only once at the start)
        if (a < b) {
            int tmp = a;
            a = b;
            b = tmp;
        }

        int c = a % b;
        while (c != 0) {
            a = b;
            b = c;
            c = a % b;
        }

        return b;
    }
}
