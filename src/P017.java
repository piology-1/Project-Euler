import java.util.Map;

public class P017 { // 21124
    private static final Map<Integer, String> numWords = Map.ofEntries(
            // The value for 0 does not matter as it is never explicitly written
            Map.entry(0, ""),

            // Numbers from 1 to 20 (special cases)
            Map.entry(1, "one"), Map.entry(2, "two"), Map.entry(3, "three"),
            Map.entry(4, "four"), Map.entry(5, "five"), Map.entry(6, "six"),
            Map.entry(7, "seven"), Map.entry(8, "eight"), Map.entry(9, "nine"),
            Map.entry(10, "ten"), Map.entry(11, "eleven"), Map.entry(12, "twelve"),
            Map.entry(13, "thirteen"), Map.entry(14, "fourteen"), Map.entry(15, "fifteen"),
            Map.entry(16, "sixteen"), Map.entry(17, "seventeen"), Map.entry(18, "eighteen"),
            Map.entry(19, "nineteen"), Map.entry(20, "twenty"),

            // Base numbers for multiples of ten (greater than 20 and less than 100)
            Map.entry(30, "thirty"),
            Map.entry(40, "forty"), Map.entry(50, "fifty"), Map.entry(60, "sixty"),
            Map.entry(70, "seventy"), Map.entry(80, "eighty"), Map.entry(90, "ninety"));

    public static void main(String[] args) {
        int limit = 1000;
        int amountOfChars = 0;

        // Iterate through numbers from 1 to 1000 and sum up the letter count
        for (int i = 1; i <= limit; i++) {
            amountOfChars += getTextRepresent(i).length();
        }

        System.out.println(amountOfChars); // 21124
    }

    private static String getTextRepresent(int number) {
        // Handle numbers less than 100 separately
        if (number < 100) {
            return textLessThan100(number);
        }

        // Special case: The number 1000 is written as "one thousand"
        if (number == 1000) {
            return "onethousand";
        }

        // Construct text representation for numbers greater than or equal to 100 but
        // less than 1000
        int hundreds = number / 100;
        int lastTwoDigits = number % 100;

        // Directly return "onehundred", "twohundred", ... for multiples of 100
        if (lastTwoDigits == 0) {
            return numWords.get(hundreds) + "hundred";
        }

        // Otherwise, append "and" followed by the last two digits (e.g., 342 →
        // "threehundredandfortytwo")
        return numWords.get(hundreds) + "hundredand" + textLessThan100(lastTwoDigits);
    }

    private static String textLessThan100(int number) {
        // Ensure this method is only used for numbers 1–99
        if (number > 99) {
            throw new IllegalArgumentException("Number exceeds 99, invalid input for this method.");
        }

        // If the number is 20 or less, or is a multiple of 10, return its predefined
        // value
        if (number <= 20 || numWords.containsKey(number)) {
            return numWords.get(number);
        }

        // Construct the text representation for numbers between 21 and 99
        int lastDigit = number % 10;
        int firstDigit = number - lastDigit;
        return numWords.get(firstDigit) + numWords.get(lastDigit);
    }
}
