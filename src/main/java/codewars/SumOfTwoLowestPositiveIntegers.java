/**
 * Create a function that returns the sum of the two lowest positive numbers given an array of minimum 4 positive integers. No floats or non-positive integers will be passed.
 * For Java, those integers will come as double precision (long).
 * For example, when an array is passed like [19, 5, 42, 2, 77], the output should be 7.
 * [10, 343445353, 3453445, 3453545353453] should return 3453455.
 */

package codewars;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SumOfTwoLowestPositiveIntegers {
    public static long sumTwoSmallestNumbers(long[] numbers) {

        long firstNumber = Long.MAX_VALUE;
        int firstNumberIndex = 0;
        long secondNumber = Long.MAX_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < firstNumber) {
                firstNumber = numbers[i];
                firstNumberIndex = i;
            }
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < secondNumber && i != firstNumberIndex) {
                secondNumber = numbers[i];
            }
        }

        return firstNumber + secondNumber;
    }


    public static long sumTwoSmallestNumbers2(long[] numbers) {
        List<Long> numbersArrayList = new ArrayList<>();

        for (int i = 0; i < numbers.length; i++) {
            numbersArrayList.add(numbers[i]);
        }
        numbersArrayList.sort(Comparator.naturalOrder());

        long sum = numbersArrayList.get(0) + numbersArrayList.get(1);

        return sum;
    }
}
