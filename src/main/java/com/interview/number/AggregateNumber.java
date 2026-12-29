package com.interview.number;

/**
 * An aggregate (additive) number is a sequence of digits that can be split into at least three numbers where
 * every number is the sum of the two preceding ones, e.g. 1111223355 -> 11 + 11 = 22, 11 + 22 = 33, 22 + 33 = 55.
 * <p>
 * Solution: try every length of the first two numbers; the rest of the sequence is then fully determined, so
 * keep matching the expected sums greedily.
 * <p>
 * Time complexity O(n^3), space complexity O(1). Numbers must fit in a long.
 */
public class AggregateNumber {

    /**
     * @param number digits, each in 0..9
     */
    public boolean isAggregate(int[] number) {
        int n = number.length;
        if (n < 3) {
            return false;
        }
        // i is the last index of the first number, j the last index of the second
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                if (matchesRest(number, getNumber(number, 0, i), getNumber(number, i + 1, j), j + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean matchesRest(int[] number, long num1, long num2, int start) {
        while (start < number.length) {
            long expected = num1 + num2;
            int end = start;
            long num3 = number[start];
            while (num3 < expected && end + 1 < number.length) {
                num3 = num3 * 10 + number[++end];
            }
            if (num3 != expected) {
                return false;
            }
            num1 = num2;
            num2 = num3;
            start = end + 1;
        }
        return true;
    }

    private long getNumber(int[] number, int start, int end) {
        long total = 0;
        for (int i = start; i <= end; i++) {
            total = total * 10 + number[i];
        }
        return total;
    }

    public static void main(String[] args) {
        AggregateNumber an = new AggregateNumber();
        int[] number = {1,1,2,2,3,3,5,5,8,8,1,4,3}; //true 11 + 22 == 33(+22) = 55(+33) = 88(+55) = 143
        int[] number1 = {1,1,2,2,3,3,5,5,8,8,1,4,4};//false 11 + 22 == 33(+55) = 88(+55) != 144
        int[] number2 = {1,1,2,2,3,2,3,4}; //true 11 + 223 = 234
        int[] number3 = {1,1,2,2,3,2,3,4,4,5,7}; //true 11 + 223 = 234(+223)=457
        int[] number4 = {1,0,0,1,0,0,2,0,0}; //true 100 + 100 = 200
        System.out.println(an.isAggregate(number));
        System.out.println(an.isAggregate(number1));
        System.out.println(an.isAggregate(number2));
        System.out.println(an.isAggregate(number3));
        System.out.println(an.isAggregate(number4));
    }
}
