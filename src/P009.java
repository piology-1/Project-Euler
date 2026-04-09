public class P009 {
    public static void main(String[] args) {
        // 3 comnditions:
        // a < b < c
        // a^2 + b^2 = c^2
        // a + b + c = 1_000

        for (int a = 1; a < 1_000; a++) {
            for (int b = a + 1; b < 1_000; b++) {
                double c = Math.sqrt(a * a + b * b);

                // Check if c has .0
                if (c % 1 == 0) {
                    if (a < b && b < c)
                        if ((a + b + c) == 1_000) {
                            System.out.println(a + " " + b + " " + (int) c);
                            System.out.println(a * b * (int) c); // 31875000
                            return;
                        }
                }
            }
        }
    }
}
