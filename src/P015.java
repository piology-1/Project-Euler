import java.math.BigInteger;

public class P015 {
    public static void main(String[] args) {

        /*
         * In an m × n grid, if you are only allowed to move right and down,
         * each path is a combination of movements. You must make exactly m
         * steps to the right and n steps down to get from the starting point
         * (top-left) to the destination (bottom-right).
         *
         * So, if you have a 20 × 20 grid, you need to make a total of 40 steps:
         * 20 steps to the right and 20 steps down. The question is: how many
         * different sequences of "R" (right movements) and "D" (downward movements)
         * can describe these 40 steps?
         *
         * The problem reduces to: How many different ways are there to arrange 20
         * "R"s in a sequence of 40 steps? Or equivalently: How many different ways
         * are there to place 20 "D"s, with the remaining steps automatically being
         * "R"s?
         *
         * This can be calculated using the binomial coefficient:
         *
         * (m + n) (m + n)!
         * ( ) = --------
         * (m ) m! * n!
         *
         * Where we calculate (40 choose 20), i.e., how to arrange 20 "R"s in a sequence
         * of 40 steps.
         * This gives us the number of possible distinct paths from the top-left to the
         * bottom-right corner.
         */

        final int SIZE = 20;

        // Calculate the binomial coefficient (40 choose 20) using the formula: (40! /
        // (20! * 20!))

        System.out.println(faculty(SIZE + SIZE).divide(faculty(SIZE).multiply(faculty(SIZE)))); // 137846528820
    }

    // Method to calculate factorial of a number
    private static BigInteger faculty(long n) {
        // Call the BigInteger version of the faculty method
        return faculty(new BigInteger("" + n));
    }

    // Recursive method to calculate factorial using BigInteger
    private static BigInteger faculty(BigInteger n) {
        // Base case: if n < 1, return 1
        if (n.compareTo(BigInteger.ONE) == -1) {
            return BigInteger.ONE;
        }

        // Recursive case: n! = n * (n-1)!
        return n.multiply(faculty(n.subtract(BigInteger.ONE)));
    }
}
