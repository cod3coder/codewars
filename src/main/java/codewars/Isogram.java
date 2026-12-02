/**
 *
 * An isogram is a word that has no repeating letters, consecutive or non-consecutive. Implement a function that determines whether a string that contains only letters is an isogram. Assume the empty string is an isogram. Ignore letter case.
 * Example: (Input --> Output)
 * "Dermatoglyphics" --> true
 * "aba" --> false
 * "moOse" --> false (ignore letter case)
 *
 */
package codewars;

public class Isogram {
    public static boolean  isIsogram(String str) {
        String[] strArray = new String[str.length()];

        for (int i = 0; i < strArray.length; i++) {
            strArray[i] = String.valueOf(str.charAt(i)).toUpperCase();
        }

        String letterCompared;

        for (int i = 0; i < strArray.length; i++) {
            letterCompared = strArray[i];

            for (int j = i + 1; j < strArray.length; j++) {
                if (letterCompared.equals(strArray[j])) {
                    return false;
                }
            }
        }

        return true;
    }
}