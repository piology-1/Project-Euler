public class P039 {
    public static void main(String[] args) {
        int limit = 1_000;
        int maxSolutions = 0;
        int maxP = 0;

        for (int p = 1; p <= limit; p++) {
            int solutionCnt = 0;

            for (int a = 1; a < p / 2; a++) {
                // The side 'a' must be less than half the perimeter 'p'.
                // This is because in any triangle, the largest side 'c' (in this case) must be
                // less than half the perimeter.
                // Therefore, 'a' (the smallest side) must also be less than half the perimeter.

                for (int b = a; b < (p - a) / 2; b++) {
                    // The side 'b' must be less than (p - a) / 2.
                    // This ensures that 'b' is smaller than 'c' (where 'c = p - a - b') to satisfy
                    // the triangle inequality.
                    // Specifically, this condition avoids iterating over invalid cases where 'b +
                    // c' is not greater than 'a'.

                    // Calculate the third side 'c' directly as the remaining part of the perimeter.
                    int c = p - a - b;

                    // Check if the sides form a right-angled triangle using the Pythagorean
                    // theorem: a^2 + b^2 = c^2.
                    if (a * a + b * b == c * c) {
                        solutionCnt++;
                    }
                }
            }

            if (solutionCnt > maxSolutions) {
                maxSolutions = solutionCnt;
                maxP = p;
            }
        }

        System.out.println(maxSolutions + " solutions for p=" + maxP); // 8 solutions for p=840
    }
}
