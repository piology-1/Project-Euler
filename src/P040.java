public class P040 {
    public static void main(String[] args) {
        int max = 1_000_000;
        int cnt = 1;
        StringBuilder concatenated = new StringBuilder();

        while (concatenated.length() <= max) {
            concatenated.append(cnt);
            cnt++;
        }

        int product = 1;
        for (int i = 1; i <= max; i *= 10) {
            // String is 0 based
            product *= Integer.parseInt("" + concatenated.charAt(i - 1));
        }

        System.out.println(product); // 210

        // Hint: This approach works correctly, but it could be optimized by calculating
        // the required digits dynamically. Building a massive string with all digits up
        // to max is memory-intensive and inefficient. Instead, consider tracking digit
        // positions directly without constructing the entire sequence.
    }
}
