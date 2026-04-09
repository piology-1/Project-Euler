import java.math.BigInteger;

public class P048 {
    public static void main(String[] args) {
        int limit = 1_000;

        BigInteger result = BigInteger.ZERO;
        for (int i = 1; i <= limit; i++) {
            BigInteger bigIntPotenz = BigInteger.ONE;
            for (int j = 1; j <= i; j++) {
                bigIntPotenz = bigIntPotenz.multiply(new BigInteger(String.valueOf(i)));
            }

            result = result.add(bigIntPotenz);
        }

        String sResult = result.toString();
        int length = sResult.length();
        System.out.println(sResult.substring(length - 10, length)); // 9110846700
    }
}
