import java.math.BigInteger;

public class P020 {
    public static void main(String[] args) {
        BigInteger tenFactory = faculty(new BigInteger("10")); // 27
        System.out.println(sumOfDigits(tenFactory));

        BigInteger hundredFactory = faculty(new BigInteger("100")); // 648
        System.out.println(sumOfDigits(hundredFactory));
    }

    private static long sumOfDigits(BigInteger number) {
        long sum = 0;

        BigInteger bigIntTen = new BigInteger("10");
        // traverse the number from back to front and add jeweils the last digit to the
        // sum retVal
        while (number.compareTo(BigInteger.ZERO) > 0) {
            // Add the last digit
            sum += number.mod(bigIntTen).longValue();

            // Remove last digit
            number = number.divide(bigIntTen);
        }

        return sum;
    }

    private static BigInteger faculty(BigInteger n) {
        // Base case
        if (n.compareTo(BigInteger.ONE) == -1) {
            return BigInteger.ONE;
        }

        return n.multiply(faculty(n.subtract(BigInteger.ONE)));
    }
}
