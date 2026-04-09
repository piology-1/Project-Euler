import java.util.ArrayList;

public class P051 {
    public static void main(String[] args) {
        for (int i = 11; true; i += 2) {
            if (!isPrime(i))
                continue;

            String sNumb = String.valueOf(i);

            // Generate patterns for the current number
            ArrayList<String> patterns = generatePatterns(sNumb);

            for (String pattern : patterns) {
                // Count primes for this pattern
                int primeCount = countPrimesForPattern(pattern);

                // Check if we found a family of 8 primes
                if (primeCount == 8) {
                    System.out.println(+i); // 120383
                    return;
                }
            }
        }
    }

    private static ArrayList<String> generatePatterns(String number) {
        ArrayList<String> patterns = new ArrayList<>();
        int n = number.length();

        // Iterate through all possible masks (except the mask with no replacements)
        for (int mask = 1; mask < (1 << n); mask++) {
            StringBuilder pattern = new StringBuilder(number);

            // Replace digits based on the mask
            for (int pos = 0; pos < n; pos++) {
                if ((mask & (1 << pos)) != 0) { // Check if the bit at `pos` is set
                    pattern.setCharAt(pos, '*');
                }
            }

            // Add the generated pattern to the list
            patterns.add(pattern.toString());
        }

        return patterns;
    }

    private static int countPrimesForPattern(String pattern) {
        int primeCount = 0;

        for (char replacement = '0'; replacement <= '9'; replacement++) {
            String replaced = pattern.replace('*', replacement);

            // Skip if the replaced number starts with 0
            if (replaced.charAt(0) == '0') {
                continue;
            }

            int candidate = Integer.parseInt(replaced);
            if (isPrime(candidate)) {
                primeCount++;
            }
        }

        return primeCount;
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
}
