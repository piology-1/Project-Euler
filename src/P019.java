public class P019 {
    public static void main(String[] args) {
        // 1.1.1900 was a Monday (Tuesday, 1st Jan 1901 is day 2)
        int dayCnt = 2;
        int sunndayCnt = 0;

        // Iterate through each year from 1st Jan 1901 to 31st Dec 2000
        for (int year = 1_901; year <= 2_000; year++) {
            for (int month = 1; month <= 12; month++) {
                // Check if the first day of the month is a Sunday
                if (dayCnt == 7) {
                    sunndayCnt++;
                }
                // Check February (for leap years)
                if (month == 2) {
                    if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                        // Leap years have 29 days, so we add 1 extra day
                        dayCnt++;
                    }
                } else if (month == 4 || month == 6 || month == 9 || month == 11) {
                    // For months with 30 days (April, June, September, November)
                    // These months contribute 2 extra days to the weekday
                    dayCnt += 2;
                } else {
                    // For months with 31 days
                    // These months contribute 3 extra days to the weekday
                    dayCnt += 3;
                }

                // Make sure the day counter wraps around (1 = Monday, ..., 7 = Sunday)
                if (dayCnt > 7) {
                    // If it exceeds 7, reset to start from Monday again
                    dayCnt -= 7;
                }
            }
        }

        System.out.println(sunndayCnt); // 171
    }
}
