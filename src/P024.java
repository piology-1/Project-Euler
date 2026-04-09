public class P024 {
    public static void main(String[] args) {
        // With 10 digits, there are 10! = 3628800 possible permutations
        String digits = "0123456789";

        // Approach using Recursion with a Breakpoint
        lexicographicPermutation("", digits); // 2783915460

        // More efficient Approach using factorials
        int target = 1_000_000;
        System.out.println(findPermutation(digits, target)); // 2783915460
    }

    private static int cnt = 0;

    private static void lexicographicPermutation(String prefix, String remeinader) {
        // Base case: Permutation is found when no characters remain
        if (remeinader.length() == 0) {
            cnt++;

            if (cnt == 1_000_000) {
                System.out.println(prefix);// 2783915460
            }

            return;
        }

        // Try every digit from the remainder
        for (int i = 0; i < remeinader.length(); i++) {
            // Add the next character to the prefix
            String newPrefix = prefix + remeinader.charAt(i);

            // Remove the current tried character from the remainder
            // This keeps all characters from 0 to i, plus all characters from i+1 to the
            // end (i.e., remove the character at position i)
            String newRemainder = remeinader.substring(0, i) + remeinader.substring(i + 1);

            // Recursively call for the next character in the permutation
            lexicographicPermutation(newPrefix, newRemainder);
        }
    }

    private static String findPermutation(String digits, int target) {
        StringBuilder result = new StringBuilder();
        int remainingPermutations = target - 1; // To adjust for 0-based index
        int n = digits.length();

        // Use factorials to determine the position of each digit
        for (int i = 0; i < n; i++) {
            int fact = factorial(n - 1 - i);
            int index = remainingPermutations / fact; // Determine the digit to use
            result.append(digits.charAt(index));
            digits = digits.substring(0, index) + digits.substring(index + 1); // Remove used digit
            remainingPermutations %= fact; // Update remaining permutations
        }

        return result.toString();
    }

    private static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

}
