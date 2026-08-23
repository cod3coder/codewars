/**
 * Implement a function that computes the difference between two lists. The function should remove all occurrences of elements from the first list (a) that are present in the second list (b). The order of elements in the first list should be preserved in the result.
 *
 * Examples
 * If a = [1, 2] and b = [1], the result should be [2].
 *
 * If a = [1, 2, 2, 2, 3] and b = [2], the result should be [1, 3].
 */

package codewars;

import java.util.ArrayList;

public class ArrayDiff {
    public static int[] arrayDiff(int[] a, int[] b) {

        ArrayList<Integer> aArrayList = new ArrayList<Integer>(toIntegerArrayList(a));
        ArrayList<Integer> bArrayList = new ArrayList<Integer>(toIntegerArrayList(b));

        aArrayList.removeAll(bArrayList);

        return toIntArrayList(aArrayList);
    }

    public static ArrayList<Integer> toIntegerArrayList(int[] intArray){
        ArrayList<Integer> integerArrayList = new ArrayList<Integer>();

        for (int i = 0; i < intArray.length; i++) {
            integerArrayList.add(intArray[i]);
        }

        return integerArrayList;
    }

    public static int[] toIntArrayList (ArrayList<Integer> integerArrayList) {
        int[] intArray = new int[integerArrayList.size()];

        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = integerArrayList.get(i);
        }

        return intArray;
    }

}
