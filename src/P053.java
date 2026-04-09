import java.math.BigInteger;

public class P053 {
    public static void main(String[] args) {
        // Define the upper limit (1 million)
        BigInteger max = new BigInteger("1000000");
        int limit = 100;
        int counter = 0;

        // Loop over values of n from 1 to 100
        for (int n = 1; n <= limit; n++) {

            // Loop over values of r from 1 to n
            for (int r = 1; r <= n; r++) {

                // Check if the combination (nCr) exceeds the max limit
                if (nOverR(n, r).compareTo(max) > 0) {
                    // If the combination exceeds the limit, increment the counter
                    counter++;
                }
            }
        }

        System.out.println(counter); // 4075
    }

    private static BigInteger nOverR(int n, int r) {
        /*
         * if (r > n / 2) {
         * r = n - r; // Symmetrie-Eigenschaft von nCr
         * }
         * BigInteger result = BigInteger.ONE;
         * for (int i = 1; i <= r; i++) {
         * result = result.multiply(BigInteger.valueOf(n - i +s
         * 1)).divide(BigInteger.valueOf(i));
         * }
         * return result;
         */

        // Using the formula: nCr = n! / (r! * (n - r)!)
        return faculty(n).divide(faculty(r).multiply(faculty(n - r)));
    }

    private static BigInteger faculty(int n) {
        return bigIntFaculty(new BigInteger(String.valueOf(n)));
    }

    private static BigInteger bigIntFaculty(BigInteger n) {

        // Base case: 0! and 1! both equal 1
        if (n.compareTo(BigInteger.TWO) == -1)
            return BigInteger.ONE;

        // Recursive case: n! = n * (n-1)!
        return n.multiply(bigIntFaculty(n.subtract(BigInteger.ONE)));
    }
}
