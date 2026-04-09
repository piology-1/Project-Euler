import java.math.BigInteger;

public class P066 {
    public static void main(String[] args) {
        int limitD = 1_000; // 7
        BigInteger maxX = BigInteger.ZERO;
        int bestD = 0;

        for (int d = 2; d <= limitD; d++) {
            // Check if d is a perfect square (no solutions in this case)
            int sqrtD = (int) Math.sqrt(d);
            if (sqrtD * sqrtD == d) {
                continue;
            }

            BigInteger x = solvePellEquation(d);
            if (x.compareTo(maxX) == 1) {
                bestD = d;
                maxX = x;
            }
        }

        System.out.println(bestD); // 661
        System.out.println(maxX); // 16421658242965910275055840472270471049
    }

    private static BigInteger solvePellEquation(int D) {
        // See: https://mathworld.wolfram.com/PellEquation.html

        BigInteger m = BigInteger.ZERO;
        BigInteger d = BigInteger.ONE;
        BigInteger a = BigInteger.valueOf((int) Math.sqrt(D));
        BigInteger initialA = a;

        // Numerators (p_n) and denominators (q_n) of convergents
        BigInteger num1 = BigInteger.ONE, num2 = a; // p_(-1) = 1, p_0 = a
        BigInteger denom1 = BigInteger.ZERO, denom2 = BigInteger.ONE; // q_(-1) = 0, q_0 = 1

        while (!num2.pow(2).subtract(BigInteger.valueOf(D).multiply(denom2.pow(2))).equals(BigInteger.ONE)) {
            m = d.multiply(a).subtract(m);
            d = BigInteger.valueOf(D).subtract(m.pow(2)).divide(d);
            a = m.add(initialA).divide(d);

            // Compute the next numerator and denominator
            BigInteger tempNum = a.multiply(num2).add(num1);
            num1 = num2;
            num2 = tempNum;

            BigInteger tempDenom = a.multiply(denom2).add(denom1);
            denom1 = denom2;
            denom2 = tempDenom;
        }

        // x is the numerator of the convergent that satisfies Pell's equation
        return num2;
    }
}
