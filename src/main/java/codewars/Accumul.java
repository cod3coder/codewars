/**
 * This time no story, no theory. The examples below show you how to write function accum:
 *
 * Examples:
 * accum("abcd") -> "A-Bb-Ccc-Dddd"
 * accum("RqaEzty") -> "R-Qq-Aaa-Eeee-Zzzzz-Tttttt-Yyyyyyy"
 * accum("cwAt") -> "C-Ww-Aaa-Tttt"
 * The parameter of accum is a string which includes only letters from a..z and A..Z.
 */

package codewars;

public class Accumul {
    public static String accum(String s) {
        s = s.toUpperCase();
        String[] arrayS = s.split("");

        for (int i = s.length() - 1; i >= 0; i--){
            String current = arrayS[i];
            for (int j = i; j > 0; j--) {
                arrayS[i] = arrayS[i] + current.toLowerCase();
            }
        }

        return String.join("-", arrayS);
    }
}