import java.math.BigInteger;

public class P063 {
    public static void main(String[] args) {
        int cnt = 0;

        // Limit n to around 100 because beyond that, only 1^n is valid (which is
        // trivial)
        for (int n = 1; n < 100; n++) {

            // Base is limited to 1-9 since 10^n always has (n+1) digits, making it invalid
            for (int base = 1; base <= 9; base++) {
                BigInteger power = BigInteger.valueOf(base).pow(n);
                int digitCount = power.toString().length();

                // If the number has exactly n digits, it's a valid case.
                if (digitCount == n) {
                    cnt++;
                }
                // If digits exceed n, higher powers will also be invalid, so we stop early.
                else if (digitCount > n) {
                    break;
                }
            }
        }

        System.out.println(cnt); // 49
    }
}
