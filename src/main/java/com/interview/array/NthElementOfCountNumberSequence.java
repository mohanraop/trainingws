package com.interview.array;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 07/20/2015
 * @author mohan rao
 *
 * Given a sequence like
 * 1 11 21 1211 111221 312211
 * Print nth element of this sequence ("look and say": each term describes the runs of digits in the previous one).
 *
 * Time complexity O(sum of the lengths of the first n terms), which grows exponentially (about 1.3^n)
 * Space complexity O(length of the nth term)
 */
public class NthElementOfCountNumberSequence {

    public List<Integer> nthElement(int n) {
        List<Integer> current = new ArrayList<>();
        current.add(1);
        for (int i = 1; i < n; i++) {
            List<Integer> result = new ArrayList<>();
            int count = 1;
            int index = 0;
            for (int j = 1; j < current.size(); j++) {
                //compare values, not Integer references.
                if (current.get(index).equals(current.get(j))) {
                    count++;
                } else {
                    result.add(count);
                    result.add(current.get(index));
                    count = 1;
                    index = j;
                }
            }
            result.add(count);
            result.add(current.get(index));
            current = result;
        }
        return current;
    }

    public static void main(String[] args) {
        NthElementOfCountNumberSequence nes = new NthElementOfCountNumberSequence();
        for (int i = 1; i <= 10; i++) {
            List<Integer> result = nes.nthElement(i);
            result.forEach(System.out::print);
            System.out.println();
        }
    }
}
