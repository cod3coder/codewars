/**
 * Given a string of digits, you should replace any digit below 5 with '0' and any digit 5 and above with '1'. Return the resulting string.
 *
 * Note: input will never be an empty string
 */

package codewars;

public class FakeBinary {
    public static String fakeBin(String numberString) {
        String[] numberStringArray = numberString.split("");
        int[] numberIntArray = new int[numberStringArray.length];

        for (int i = 0; i < numberStringArray.length ; i++) {
            numberIntArray[i] = Integer.parseInt(numberStringArray[i]);

            if (numberIntArray[i] < 5) {
                numberIntArray[i] = 0;
            } else {
                numberIntArray[i] = 1;
            }
            numberStringArray[i] = String.valueOf(numberIntArray[i]);
        }
        return String.join("", numberStringArray);
    }


    public static String fakeBin2 (String numberString) {
        return numberString.replaceAll("[0-4]", "0").replaceAll("[5-9]", "1");
    }
}
