/**
 * Build Tower
 * Build a pyramid-shaped tower, as an array/list of strings, given a positive integer number of floors. A tower block is represented with "*" character.
 *
 * For example, a tower with 3 floors looks like this:
 *
 * [
 *   "  *  ",
 *   " *** ",
 *   "*****"
 * ]
 * And a tower with 6 floors looks like this:
 *
 * [
 *   "     *     ", 10
 *   "    ***    ", 8
 *   "   *****   ", 6
 *   "  *******  ", 4
 *   " ********* ", 2
 *   "***********"  0
 * ]
 */

package codewars;

import java.util.Arrays;

public class BuildTower {
    public static String[] towerBuilder(int nFloors) {
        String[] arrayNFloors = new String[nFloors];
        Arrays.fill(arrayNFloors, "");
        int asterisks = findOdd(nFloors);
        int spaces = 0;

        for (int i = arrayNFloors.length - 1; i >= 0; i--) {
            for (int j = 0; j < spaces; j++){
                    arrayNFloors[i] += " ";
            }
            for (int k = asterisks; k > 0; k--){
                arrayNFloors[i] += "*";
            }

            for (int l = 0; l < spaces; l++){
                arrayNFloors[i] += " ";
            }
            spaces++;
            asterisks -= 2;
        }

        for (int i = 0; i < arrayNFloors.length; i++) {
            IO.println(arrayNFloors[i]);
        }

        return arrayNFloors;
    }

    public static int findOdd(int n) {
        int odd = -1;

        for (int i = 0; i < n; i++) {
            odd += 2;
        }

        return odd;
    }
}