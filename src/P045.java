public class P045 {
    public static void main(String[] args) {
        solution1();
        solution2();
    }

    private static void solution1() {
        long result = 0;

        // Start with n = 144, since we are searching for the next hexagonal number
        // after H143 = 40755 (given in the exercise)
        long n = 144;

        // It applies to: Hn < Pn < Tn
        while (true) {
            // Calculate the nth hexagonal number Hn
            long Hn = calcHn(n);

            // Try to find the next pentagonal number Pn that matches Hn
            long Pn = calcPn(n);
            long PnCnt = n;
            while (Pn < Hn) {
                if (Hn == Pn) {
                    // Match found between Hn and Pn
                    break;
                }
                Pn = calcPn(PnCnt);
                PnCnt++;
            }

            // Now try to find the corresponding triangular number Tn that matches Pn
            long Tn = calcTn(PnCnt);
            long TnCnt = PnCnt;
            while (Tn < Pn) {
                if (Pn == Tn) {
                    // Match found between Pn and Tn
                    break;
                }
                Tn = calcTn(TnCnt);
                TnCnt++;
            }

            // If all three numbers are equal (Tn == Pn == Hn), we have the result
            if (Tn == Pn && Pn == Hn) {
                result = Tn; // Tn == Pn == Hn
                break;
            }

            // Increment n to check the next hexagonal number
            n++;
        }

        System.out.println(result); // 1533776805
    }

    private static long calcHn(long n) {
        return n * (2 * n - 1);
    }

    private static long calcPn(long n) {
        return n * (3 * n - 1) / 2;
    }

    private static long calcTn(long n) {
        return n * (n + 1) / 2;
    }

    private static void solution2() {
        long result = 0;

        long n = 144;
        while (true) {
            // Calculate the nth hexagonal number Hn
            long Hn = n * (2 * n - 1);

            // Check if Hn is also pentagonal and triangular
            if (isPentagonal(Hn) && isTriangular(Hn)) {
                // Found the number that satisfies all three conditions
                result = Hn;
                break;
            }

            n++; // Increment to check the next hexagonal number
        }

        System.out.println(result); // 1533776805
    }

    private static boolean isTriangular(long Tn) {
        // The triangular number formula is: Tn = n(n + 1) / 2
        // Rearrange into a quadratic equation: n^2 + n - 2Tn = 0
        // Use pq-formula: x = -p/2 ± sqrt((p/2)^2 - q), where p = 1, q = -2Tn
        double p = 1;
        double q = -2 * Tn;
        double n = -p / 2 + Math.sqrt((p / 2) * (p / 2) - q);

        // n must be a whole number and positive
        return n == (long) n;
    }

    private static boolean isPentagonal(long Pn) {
        // The pentagonal number formula is: Pn = n(3n - 1) / 2
        // Rearrange into a quadratic equation: 3n^2 - n - 2Pn = 0
        // Use pq-formula: x = -p/2 ± sqrt((p/2)^2 - q), where p = -1/3, q = -2/3 * Pn
        double p = -1.0 / 3.0;
        double q = -2.0 / 3.0 * Pn;
        double n = -p / 2 + Math.sqrt((p / 2) * (p / 2) - q);

        return n == (long) n;
    }

    private static boolean isHexagonal(long Hn) {
        // The hexagonal number formula is: Hn = n(2n - 1)
        // Rearrange into a quadratic equation: 2n^2 - n - Hn = 0
        // Use pq-formula: x = -p/2 ± sqrt((p/2)^2 - q), where p = -1/2, q = -Hn/2
        double p = -1.0 / 2.0;
        double q = -Hn / 2.0;
        double n = -p / 2 + Math.sqrt((p / 2) * (p / 2) - q);

        return n == (long) n;
    }
}
