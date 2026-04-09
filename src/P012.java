public class P012 {
    public static void main(String[] args) {
        long triangleNumber = 0;
        long cnt = 1;

        // Loop until we find the triangle number with more than 500 divisors
        while (true) {
            // Calculate the nth triangle number

            triangleNumber += cnt;

            // Check if the triangle number has more than 500 divisors
            if (countDivisors(triangleNumber) > 500) {
                break;
            }

            cnt++;
        }

        System.out.println(triangleNumber); // 76576500

    }

    private static int countDivisors(long number) {
        int divisorCount = 0;

        // We only need to check up to the sqrt(number), because divisors come in pairs.
        // If number = x * y, at least one of the divisors (x or y) must be less than or
        // equal to sqrt(number). If both x and y were greater than sqrt(number), their
        // product would exceed the value of the number.
        long limit = (long) Math.sqrt(number);
        for (long i = 1; i <= limit; i++) {
            if (number % i == 0) {
                divisorCount++;

                // Count the complementary divisor (number / i), but avoid double-counting
                // Example: If number = 36 and i = 4, we have 'i = 4' and 'number / i = 9'
                // suitable divisors. So, count both 4 and 9 as divisors.
                // But,
                // Example: If number = 36 and i = 6, we have both 'i = 6' and 'number / i = 6'
                // as suitable divisors. We should count 6 only once, not twice.
                if (number / i != i) {
                    divisorCount++;
                }
            }
        }

        return divisorCount;
    }
}
