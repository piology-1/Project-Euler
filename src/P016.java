import java.math.BigInteger;

public class P016 {
    public static void main(String[] args) {
        int limit = 1000;

        BigInteger twoSquare1000 = BigInteger.ONE;
        for (int i = 1; i <= limit; i++) {
            twoSquare1000 = twoSquare1000.multiply(BigInteger.TWO);
        }

        BigInteger bigIntTen = new BigInteger("10");
        long sumOfDigits = 0;
        while (twoSquare1000.compareTo(BigInteger.ZERO) > 0) {
            // Add the last digit to the sum
            sumOfDigits += twoSquare1000.mod(bigIntTen).longValue();

            // Truncate the last digit
            twoSquare1000 = twoSquare1000.divide(bigIntTen);
        }

        System.out.println(sumOfDigits); // 1366
    }
}
