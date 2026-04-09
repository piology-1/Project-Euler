public class P010 {
    public static void main(String[] args) {
        // long limit = 10;
        long limit = 2_000_000;
        long sum = 0;
        for (long i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                sum += i;
            }
        }

        System.out.println(sum); // 142913828922
    }

    private static boolean isPrime(long n) {
        if (n <= 1)
            return false;
        if (n <= 3)
            return true;
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        long limit = (long) Math.sqrt(n);
        for (int i = 5; i <= limit; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }
}
