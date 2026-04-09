public class P005 {
    private static final int LIMIT = 20;

    public static void main(String[] args) {
        int number = 1;
        while (true) {
            // Check if the number is divisible by all numbers from 1 to LIMIT
            if (isDivisableByAll(number)) {
                break;
            }

            number++;
        }

        System.out.println(number); // 232792560
    }

    private static boolean isDivisableByAll(int number) {
        // Start with 2 since every number is divisible by 1
        for (int i = 2; i <= LIMIT; i++) {

            // If a divisor is found where the remainder is not 0, return false
            if (number % i != 0) {
                return false;
            }
        }

        // Number is divisible without a remainder by all numbers from 2 to LIMIT
        return true;
    }
}
