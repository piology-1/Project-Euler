import java.util.HashSet;

public class P064 {

    public static void main(String[] args) {
        int oddPeriodCount = 0;
        int maxN = 10_000;

        for (int n = 2; n <= maxN; n++) {
            // Skip perfect squares (they have no repeating continued fraction
            // -> divison by 0)
            if (Math.sqrt(n) % 1 == 0)
                continue;

            if (getContinuedFractionPeriod(n) % 2 != 0) {
                oddPeriodCount++;
            }
        }

        System.out.println(oddPeriodCount); // 1322
    }

    private static int getContinuedFractionPeriod(int n) {
        // See 'Canonical form and repetend':
        // https://en.wikipedia.org/wiki/Periodic_continued_fraction
        int a0 = (int) Math.sqrt(n);
        int m = 0, d = 1, a = a0; // Initial values for m, d, a
        int periodCnt = 0;

        // Store (m, d, a) to detect cycles
        HashSet<String> seen = new HashSet<>();

        while (true) {
            // Compute next values based on the recurrence formula:
            m = d * a - m; // m_n+1
            d = (n - m * m) / d; // d_n+1
            a = (a0 + m) / d; // a_n+1

            // Check if the current sequence is already in the set
            String state = m + "," + d + "," + a;
            if (seen.contains(state))
                break; // Stop when cycle repeats

            // Save the sequence in the HashSet
            seen.add(state);
            periodCnt++;
        }

        return periodCnt;
    }
}
