public class P041 {
    private static int largest = 0;

    public static void main(String[] args) {
        // Iterate through permutations of digits from 1 to 9 incrementally
        String digits = "";
        for (int length = 1; length <= 9; length++) {

            digits += length; // Add the next digit to the sequence
            permute("", digits);
        }

        System.out.println(largest); // 7652413
    }

    private static void permute(String prefix, String remainder) {
        // Base case: Check the current permutation if no characters remain
        if (remainder.isEmpty()) {
            int number = Integer.parseInt(prefix);

            if (number > largest && isPrime(number)) {
                largest = number;
            }
            return;
        }

        // Generate permutations by fixing each character in the remainder
        for (int i = 0; i < remainder.length(); i++) {
            String newPrefix = prefix + remainder.charAt(i);
            String newRemainder = remainder.substring(0, i) + remainder.substring(i + 1);
            permute(newPrefix, newRemainder);
        }
    }

    private static boolean isPrime(int n) {
        if (n < 2)
            return false;
        if (n < 4)
            return true; // 2 and 3 are prime
        if (n % 2 == 0)
            return false; // Eliminate even numbers

        int sqrt = (int) Math.sqrt(n);
        for (int i = 5; i <= sqrt; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
