package com.interview.number;

/**
 * Russian peasant multiplication: double a and halve b; whenever b is odd add a to the result.
 * b is treated as an unsigned bit pattern (unsigned shift), so negative operands work too and the result
 * wraps exactly like the {@code *} operator.
 * <p>
 * Time complexity O(number of bits of b).
 * <p>
 * Test cases: zero, negative numbers.
 * <p>
 * http://www.geeksforgeeks.org/fast-multiplication-method-without-using-multiplication-operator-russian-peasants-algorithm/
 */
public class RussianPeasantMultiplication {

    public int multiply(int a,int b){
        int res = 0;
        while(b != 0){
            if((b & 1) != 0){
                res += a;
            }
            a = a<<1;
            b = b>>>1;
        }
        return res;
    }
    
    public static void main(String[] args){
        RussianPeasantMultiplication rpm = new RussianPeasantMultiplication();
        System.out.println(rpm.multiply(7, 13));
        System.out.println(rpm.multiply(7, -13));
    }
}
