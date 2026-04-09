public class P001 {
    public static void main(String[] args) throws Exception {

        int limit = 1_000;
        int sum = 0;

        for (int i = 0; i < limit; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                sum += i;
            }
        }

        System.out.println("Sum of all multiples below " + limit + ": " + sum); // 233168
    }
}
