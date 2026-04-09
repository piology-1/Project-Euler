public class P014 {
    public static void main(String[] args) {
        int maxChainLength = 0;
        long number = 0;

        for (long i = 1; i < 1_000_000; i++) {
            int currChainLength = chainLengthOf(i);
            if (currChainLength > maxChainLength) {
                maxChainLength = currChainLength;
                number = i;
            }
        }

        System.out.println(number + " with " + maxChainLength + " parts"); // 837799 with 525 parts
    }

    private static int chainLengthOf(long n) {
        // Add the number isself o be a part of the chain as well
        int length = 1;
        while (n != 1) {
            if (n % 2 == 0) {
                // Even numbers
                n = n / 2;
            } else {
                // Odd numbers
                n = 3 * n + 1;
            }

            length++;
        }

        return length;
    }
}
