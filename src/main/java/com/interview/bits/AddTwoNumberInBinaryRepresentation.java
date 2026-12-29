package com.interview.bits;

/**
 * Adding numbers using only bit operations.
 * <ul>
 *   <li>{@link #add(char[], char[])}: add two bit strings (most significant bit first), O(max(m, n)).</li>
 *   <li>{@link #addTwoNumbersWithoutArithmeticOperator}: ripple-carry adder over all 32 bits.</li>
 *   <li>{@link #addTwoNumbersWithoutArithmeticOperatorFaster}: xor gives the sum without carry, and gives
 *       the carry; repeat until there is no carry. O(32) iterations at most.</li>
 * </ul>
 * http://www.geeksforgeeks.org/add-two-bit-strings/
 * http://www.geeksforgeeks.org/binary-representation-of-a-given-number/
 * http://www.geeksforgeeks.org/add-two-numbers-without-using-arithmetic-operators/
 */
public class AddTwoNumberInBinaryRepresentation {

    /**
     * Adds two binary strings. The result must fit in an int (at most 31 result bits).
     */
    public int add(char[] num1, char[] num2) {
        int index1 = num1.length - 1;
        int index2 = num2.length - 1;
        int carry = 0;
        int result = 0;
        int index = 0;
        while (index1 >= 0 || index2 >= 0) {
            int r1 = index1 >= 0 ? num1[index1--] - '0' : 0;
            int r2 = index2 >= 0 ? num2[index2--] - '0' : 0;
            result |= (r1 ^ r2 ^ carry) << index;
            carry = (r1 & r2) | (r1 & carry) | (r2 & carry);
            index++;
        }
        // a final carry becomes the new most significant bit
        return result | carry << index;
    }

    public int addTwoNumbersWithoutArithmeticOperator(int num1, int num2) {
        int carry = 0;
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int r1 = (num1 >>> i) & 1;
            int r2 = (num2 >>> i) & 1;
            result |= (r1 ^ r2 ^ carry) << i;
            carry = (r1 & r2) | (r1 & carry) | (r2 & carry);
        }
        return result;
    }

    public int addTwoNumbersWithoutArithmeticOperatorFaster(int num1, int num2) {
        while (num2 != 0) {
            int carry = num1 & num2;
            num1 = num1 ^ num2;
            num2 = carry << 1;
        }
        return num1;
    }

    public void printResult(int num) {
        StringBuilder sb = new StringBuilder(32);
        for (int i = 1 << 31; i != 0; i >>>= 1) {
            // != 0 rather than > 0: for the sign bit (num & i) is negative
            sb.append((num & i) != 0 ? '1' : '0');
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        AddTwoNumberInBinaryRepresentation anp = new AddTwoNumberInBinaryRepresentation();
        int result = anp.add("1010001110".toCharArray(), "10011".toCharArray());
        System.out.println(result + " (expected " + (0b1010001110 + 0b10011) + ")");
        System.out.println(anp.add("1".toCharArray(), "1".toCharArray()) + " (expected 2)");
        System.out.println(anp.add("0".toCharArray(), "10".toCharArray()) + " (expected 2)");
        System.out.println(anp.addTwoNumbersWithoutArithmeticOperator(296, 5662));
        System.out.println(anp.addTwoNumbersWithoutArithmeticOperatorFaster(296, -5662));
        anp.printResult(result);
        anp.printResult(-1);
    }
}
