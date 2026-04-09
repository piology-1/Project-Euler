public class P021 {
    public static void main(String[] args) {
        int sumOfAllPairs = 0;

        for (int n = 1; n < 10_000; n++) {
            int b = getSumOfProperDivisors(n); // d(a)
            int a = getSumOfProperDivisors(b); // d(b)

            // Avoids duplicate pairs
            if (a == n && a != b && n < b) {
                // Add both numbers at once
                sumOfAllPairs += a + b;
            }
        }

        System.out.println(sumOfAllPairs); // 31626
    }

    private static int getSumOfProperDivisors(int n) { // d(n)
        // 1 is always a real divisor
        int sumOfProperDividers = 1;

        // Only iterate up to sqrt(n) (more efficient)
        int limit = (int) Math.sqrt(n);
        for (int i = 2; i <= limit; i++) {
            if (n % i == 0) {
                // If 'i' is a divisor of 'n', add it to the sum
                sumOfProperDividers += i;

                // 'n / i' is the paired divisor corresponding to 'i'
                // For example, if n = 36 and i = 3, then 'n / i = 36 / 3 = 12'.
                // Both 3 and 12 are divisors of 36, so we add them to the sum.
                // However, if i == sqrt(n) (e.g., n = 36, i = 6), then 'n / i = 6'.
                // In this case, we add 'i' (6) only once to avoid duplicate entries.
                if (i != n / i) {
                    sumOfProperDividers += n / i;
                }
            }
        }

        return sumOfProperDividers;
    }
}
