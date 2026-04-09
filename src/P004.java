public class P004 {
    public static void main(String[] args) {
        // int digitMax = 99;
        int digitMax = 999;
        int maxProduct = 0;
        for (int i = 1; i <= digitMax; i++) {
            for (int j = 1; j <= digitMax; j++) {
                int product = i * j;
                // if (product > maxProduct && isPalindrome(product)) {
                if (product > maxProduct && isPalindromeMoreEfficient(product)) {
                    maxProduct = product;
                }
            }
        }

        System.out.println(maxProduct); // 906609
    }

    public static boolean isPalindrome(int number) {
        String sNumber = "" + number;

        for (int i = 0; i < sNumber.length() / 2; i++) {
            char firstChar = sNumber.charAt(i);
            char lastChar = sNumber.charAt(sNumber.length() - i - 1);
            if (firstChar != lastChar) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPalindromeMoreEfficient(int number) {
        // Handle negative numbers and numbers that end with 0 (except 0 itself)
        if (number < 0 || (number % 10 == 0 && number != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (number > reversedHalf) {
            reversedHalf = reversedHalf * 10 + number % 10;
            number /= 10;
        }

        // If the length is even, number should be equal to reversedHalf
        // If the length is odd, reversedHalf / 10 should be equal to number
        return number == reversedHalf || number == reversedHalf / 10;
    }

}
