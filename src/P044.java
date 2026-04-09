import java.util.ArrayList;

public class P044 {
    public static void main(String[] args) {
        long[] result = solve();
        long mindD = result[0];
        long pK = result[1];
        long pJ = result[2];

        System.out.println(mindD); // 5482660
        System.out.println(pK); // 7042750
        System.out.println(pJ); // 1560090
    }

    private static long[] solve() {
        // Array to hold the result: [minD, Pk, Pj]
        long[] retVal = new long[3];

        // To store pentagonal numbers dynamically
        ArrayList<Long> pentagonals = new ArrayList<>();

        // Start with the largest possible value for minD
        long minD = Long.MAX_VALUE;

        // Infinite loop until we find the result
        int n = 1;
        while (true) {
            // Generate the next pentagonal number using the formula Pn = n(3n-1)/2
            long pN = n * (3 * n - 1) / 2;
            pentagonals.add(pN);
            n++;

            // Compare the newly added pentagonal number with all previous numbers
            for (int j = 0; j < pentagonals.size() - 1; j++) {
                long pJ = pentagonals.get(j);
                long d = pN - pJ;
                long sum = pN + pJ;

                // Check if both sum and difference are pentagonal
                if (isPentagonal(d) && isPentagonal(sum)) {
                    minD = Math.min(minD, d);

                    // Store the results
                    retVal[0] = minD; // The minimum difference
                    retVal[1] = pN; // Pk (the larger pentagonal number)
                    retVal[2] = pJ; // Pj (the smaller pentagonal number)

                    // Exit immediately once a valid pair is found
                    return retVal;
                }
            }
        }
    }

    private static boolean isPentagonal(long pN) {
        /*
         * Pn = n(3n-1)/2
         * Pn*2 = n(3n-1)
         * Pn*2 = 3n^2-n
         * ==> 3n^2-n-Pn*2 = 0
         * Now abc formula with a = 3, b = -1, c = -2Pn
         * 
         * Formula for the nth pentagonal number:
         * Pn = n(3n - 1) / 2
         * Rearrange to form a quadratic equation:
         * 2*Pn = n(3n - 1) -> 3n^2 - n - 2Pn = 0
         * Use the quadratic (abc) formula with:
         * a = 3, b = -1, c = -2Pn
         * 
         * Link for quadratic formula reference:
         * https://www.oberprima.com/wp-content/uploads/2018/08/Loesungsformel_quadratische_Gleichungen_Diskriminante_beachten.jpg
         */

        // Reverse the formula to solve for n: n = (1 + sqrt(1 + 24x)) / 6
        double n = (1 + Math.sqrt(1 + 24 * pN)) / 6;

        // n must be a whole number
        return n == (long) n;
    }
}
