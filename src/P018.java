public class P018 {
    public static void main(String[] args) {
        // Initialize the triangle as a 2D array (you can expand this array as needed)
        int[][] triangleSmall = new int[][] {
                { 3 },
                { 7, 4 },
                { 2, 4, 6 },
                { 8, 5, 9, 3 } };
        System.out.println(calculateMaxSum(triangleSmall)); // 23

        int[][] triangleBig = {
                { 75 },
                { 95, 64 },
                { 17, 47, 82 },
                { 18, 35, 87, 10 },
                { 20, 4, 82, 47, 65 },
                { 19, 1, 23, 75, 3, 34 },
                { 88, 2, 77, 73, 7, 63, 67 },
                { 99, 65, 4, 28, 6, 16, 70, 92 },
                { 41, 41, 26, 56, 83, 40, 80, 70, 33 },
                { 41, 48, 72, 33, 47, 32, 37, 16, 94, 29 },
                { 53, 71, 44, 65, 25, 43, 91, 52, 97, 51, 14 },
                { 70, 11, 33, 28, 77, 73, 17, 78, 39, 68, 17, 57 },
                { 91, 71, 52, 38, 17, 14, 91, 43, 58, 50, 27, 29, 48 },
                { 63, 66, 4, 68, 89, 53, 67, 30, 73, 16, 69, 87, 40, 31 },
                { 4, 62, 98, 27, 23, 9, 70, 98, 73, 93, 38, 53, 60, 4, 23 }
        };
        System.out.println(calculateMaxSum(triangleBig)); // 1074
    }

    // Uses dynamisc programming, by updating the max value directly in the triangle
    private static int calculateMaxSum(int[][] triangle) {
        // Create a copy of the triangle array to store intermediate results (dynamic
        // programming array)
        int[][] dp = new int[triangle.length][];
        for (int i = 0; i < triangle.length; i++) {
            // Copy each row of the triangle
            dp[i] = triangle[i].clone();
        }

        // Start from the second-to-last row and move upwards
        for (int row = dp.length - 2; row >= 0; row--) {
            for (int col = 0; col < dp[row].length; col++) {
                // Update the current element by adding the maximum of the two possible numbers
                // in the row below (therefore +1)
                int leftBelow = dp[row + 1][col];
                int rightBelow = dp[row + 1][col + 1];
                dp[row][col] += Math.max(leftBelow, rightBelow);
            }
        }

        // The top element now contains the maximum sum
        return dp[0][0];
    }
}
