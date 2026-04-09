public class P002 {
    public static void main(String[] args) {
        // int limit = 10;
        // System.out.println(fib(10));
        // System.out.println(sum);

        int limit = 4_000_000;

        // The first two Fibonacci numbers
        int a = 1, b = 2;
        int sumEven = 0;

        while (a <= limit) {
            // Check whether the number is even
            if (a % 2 == 0) {
                sumEven += a;
            }

            // Calculation of the next Fibonacci term
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println("The sum of the even Fibonacci numbers is less than 4 million: " + sumEven); // 4613732

        // int sum = 0, num = 1, prev = 0, temp = 0;
        // while (num < limit) {
        // temp = num;
        // num += prev;
        // prev = temp;
        // if (num % 2 == 0) {
        // sum += num;
        // }
        // }
        // System.out.println(sum); // 4613732
    }

    private static Long fib(long number) {
        // Base case
        if (number < 2) {
            return 1L;
        }

        return fib(number - 1) + fib(number - 2);
    }
}
