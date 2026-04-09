import java.math.BigInteger;

public class P025 {
    public static void main(String[] args) {
        System.out.println(fibIterativ()); // 4782
    }

    private static int fibIterativ() {
        BigInteger first = BigInteger.ZERO; // fib(0)
        BigInteger second = BigInteger.ONE; // fib(1)

        int index = 2; // Starting from fib(2)
        while (true) {
            BigInteger nextFib = first.add(second);
            first = second;
            second = nextFib;

            // Check if the number has 1000 digits
            if (nextFib.toString().length() == 1000) {
                return index;
            }

            index++;
        }

        // int first = 0; // fib(0)
        // int second = 1; // fib(1)

        // // Starting with 2, because the first and second fibs are given for the start
        // int index = 2;
        // while (true) {
        // int nextFib = first + second;
        // first = second;
        // second = nextFib;

        // // Check the length of the number. If length == 1000 return index
        // if (("" + nextFib).length() == 1000) {
        // return index;
        // }

        // index++;
        // }
    }
}
