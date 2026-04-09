import java.math.BigInteger;
import java.util.HashSet;

public class P029 {
    public static void main(String[] args) {
        int aLow = 2;
        int bLow = 2;
        int aHigh = 100;
        int bHigh = 100;

        HashSet<BigInteger> set = new HashSet<BigInteger>();

        for (int i = aLow; i <= aHigh; i++) {
            for (int j = bLow; j <= bHigh; j++) {
                set.add(aPowB(i, j));
            }
        }

        System.out.println(set.size()); // 9183
    }

    private static BigInteger aPowB(int a, int b) {
        BigInteger bigIntA = new BigInteger(String.valueOf(a));
        BigInteger retVal = BigInteger.ONE;

        for (int i = 1; i <= b; i++) {
            retVal = retVal.multiply(bigIntA);
        }

        return retVal;
    }
}
