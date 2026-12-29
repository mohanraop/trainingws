package com.interview.number;

/**
 * Count trailing zeros of num!, which is the number of factors 5 in 1..num.
 * Consider 625. num/5 counts the multiples of 5, num/25 the numbers contributing a second 5, and so on.
 * Dividing num repeatedly (instead of multiplying the power of 5) cannot overflow.
 * <p>
 * Time complexity O(log_5(num)).
 * <p>
 * 150qs hard section
 */
public class Trailing0sinFactorial {

    public int trailing0s(int num){
        int count = 0;
        while(num >= 5){
            num /= 5;
            count += num;
        }
        return count;
    }

    public static void main(String[] args){
        Trailing0sinFactorial t0 = new Trailing0sinFactorial();
        System.out.println(t0.trailing0s(625));
        System.out.println(t0.trailing0s(146));
        System.out.println(t0.trailing0s(1046));
        System.out.println(t0.trailing0s(4617));
        System.out.println(t0.trailing0s(Integer.MAX_VALUE));
    }
}
