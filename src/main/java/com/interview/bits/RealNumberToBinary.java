package com.interview.bits;

/**
 * Exercise 5.2 150 qs
 * Print the binary representation of a real number in [0, 1): repeatedly multiply by 2 and take the integer
 * part as the next bit. Print ERROR if it cannot be represented in 32 characters.
 */
public class RealNumberToBinary {

    public void print(double num) {
        // 1 itself is excluded too: doubling it would produce a "2" digit
        if (num >= 1 || num < 0) {
            System.out.println("ERROR");
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("0.");
        while (num > 0) {
            if (stringBuilder.length() >= 32) {
                System.out.println("ERROR");
                return;
            }
            num *= 2;
            if (num >= 1) {
                stringBuilder.append('1');
                num -= 1;
            } else {
                stringBuilder.append('0');
            }
        }
        System.out.println(stringBuilder);
    }

    public static void main(String[] args) {
        RealNumberToBinary rnb = new RealNumberToBinary();
        rnb.print(0.8125);
        rnb.print(0.72);
        rnb.print(1.0);
    }
}
