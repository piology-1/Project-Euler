import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P062 {
    public static void main(String[] args) {
        SolveExerciseExample(); // 41063625

        // We're looking for 5 permutations of cubes
        int permutations = 5;

        long result = 0;

        // HashMap to store cubes based on sorted digits
        Map<String, List<Long>> cubePermutations = new HashMap<>();

        // Start with a higher number since we expect larger cubes to give more
        // permutations
        for (int i = 300; true; i++) {
            // Calculate the cube of i
            long cube = (long) i * i * i;

            // Sort the digits of the cube
            String sortedDigits = toSortedDigitString(cube);

            // Put the cube in the map, using sorted digits as the key
            cubePermutations.putIfAbsent(sortedDigits, new ArrayList<>());
            cubePermutations.get(sortedDigits).add(cube);

            // If there are exactly 'permutations' cubes with the same sorted digits
            if (cubePermutations.get(sortedDigits).size() == permutations) {
                // Save the smallest cube
                result = cubePermutations.get(sortedDigits).get(0);

                break;
            }
        }

        System.out.println(result); // 127035954683
    }

    private static String toSortedDigitString(long cube) {
        char[] digits = Long.toString(cube).toCharArray();
        Arrays.sort(digits);
        return new String(digits);
    }

    // #region exercise example
    private static void SolveExerciseExample() {
        int permutations = 3;
        long cube = 0;
        for (int i = 344; true; i++) {
            cube = i * i * i;
            if (permutations == countCubePermutations(cube) / 2) { // Remove doubly counted (divide by 2)
                break;
            }
        }

        System.out.println(cube); //
    }

    private static int permutationCnt = 0;

    private static int countCubePermutations(long cube) {
        // Reset counter for each call
        permutationCnt = 0;

        // Call permuteAll to set the new value for permutationCnt
        permuteAll("", Long.toString(cube));

        // Return the new set counter
        return permutationCnt;
    }

    private static void permuteAll(String prefix, String remainder) {
        // Skip any permutations where the number starts with 0 (not a valid 10-digit
        // number)
        if (prefix.equals("0")) {
            return;
        }

        // Base case: Permutation is found when no characters remain
        if (remainder.length() == 0) {
            long number = Long.parseLong(prefix);

            // Check if the number satisfies the substring divisibility condition
            if (isCube(number)) {
                permutationCnt++;
            }

            return;
        }

        // Try every digit from the remainder
        for (int i = 0; i < remainder.length(); i++) {
            // Add the next character to the prefix
            String newPrefix = prefix + remainder.charAt(i);

            // Remove the current tried character from the remainder
            // This keeps all characters from 0 to i, plus all characters from i+1 to the
            // end (i.e., remove the character at position i)
            String newRemainder = remainder.substring(0, i) + remainder.substring(i + 1);

            // Recursively call for the next character in the permutation
            permuteAll(newPrefix, newRemainder);
        }
    }

    private static boolean isCube(long cube) {
        long n = (long) Math.cbrt(cube);
        return (n * n * n) == cube;
    }

    // #endregion
}
