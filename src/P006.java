public class P006 {
    public static void main(String[] args) {
        int lmit = 100;

        long sumOfSquares = 0;
        long squaresOfSum = 0;

        for (int i = 1; i <= lmit; i++) {
            sumOfSquares += i * i;
            squaresOfSum += i;
        }

        squaresOfSum = squaresOfSum * squaresOfSum;

        long diff = squaresOfSum - sumOfSquares;
        System.out.println(diff); // 25164150
    }
}
