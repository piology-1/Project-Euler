public class P033 {
    public static void main(String[] args) {
        int numeratorProduct = 1;
        int denominatorProduct = 1;

        for (int numerator = 1; numerator < 100; numerator++) {
            for (int denominator = numerator + 1; denominator < 100; denominator++) {
                // Avoid trivial examples (e.g. if both numbers are multiples of 10)
                if (numerator % 10 == 0 && denominator % 10 == 0) {
                    continue;
                }

                // Check the condition for 'curious fraction'
                if (isCuriousFraction(numerator, denominator)) {
                    numeratorProduct *= numerator;
                    denominatorProduct *= denominator;
                }

            }
        }

        int gcd = gcd(numeratorProduct, denominatorProduct);
        numeratorProduct /= gcd;
        denominatorProduct /= gcd;

        System.out.println(denominatorProduct);
    }

    private static boolean isCuriousFraction(int numerator, int denominator) {
        int num1 = numerator / 10; // Tens digit of the numerator
        int num2 = numerator % 10; // Units digit of the numerator
        int den1 = denominator / 10; // Tens digit of the denominator
        int den2 = denominator % 10; // Units digit of the denominator

        // Check if removing a common digit gives the same fraction
        if (num2 == den1 && den2 != 0) { // Case where the shared digit is num2/den1
            return (double) numerator / denominator == (double) num1 / den2;
        }
        if (num1 == den2 && den1 != 0) { // Case where the shared digit is num1/den2
            return (double) numerator / denominator == (double) num2 / den1;
        }

        return false; // Not a "curious fraction"
    }

    // Method for calculating the greatest common divisor (GCD) - Euclid
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}