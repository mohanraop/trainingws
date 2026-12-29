package com.interview.array;

import java.util.ArrayList;
import java.util.List;

/**
 * Find all elements that appear more than n/k times in an array.
 *
 * "Tetris" (generalised Boyer-Moore majority vote) approach: there can never be more than k-1 elements that occur
 * more than n/k times, so keep k-1 candidate slots. When a new element finds no matching or free slot, decrement
 * every slot (like clearing a full row in Tetris). Survivors are only candidates and are verified with a second pass.
 *
 * Time complexity O(n*k)
 * Space complexity O(k)
 *
 * A HashMap of counts is simpler, but uses O(n) space; this approach is about saving that space.
 *
 * http://www.geeksforgeeks.org/given-an-array-of-of-size-n-finds-all-the-elements-that-appear-more-than-nk-times/
 */
public class FindElementsOccurringNByKTimesTetris {

    public static class Pair {
        public int element;
        public int count;
    }

    public List<Integer> elementsOccurringMoreThanNByK(int[] arr, int k) {
        if (k < 2) {
            throw new IllegalArgumentException("k must be at least 2");
        }
        Pair[] p = new Pair[k - 1];
        for (int i = 0; i < p.length; i++) {
            p[i] = new Pair();
        }
        for (int value : arr) {
            if (!incrementMatching(p, value) && !placeInFreeSlot(p, value)) {
                for (Pair pair : p) {
                    pair.count--;
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        for (Pair pair : p) {
            if (pair.count > 0) {
                int count = 0;
                for (int value : arr) {
                    if (value == pair.element) {
                        count++;
                    }
                }
                if (count > arr.length / k) {
                    result.add(pair.element);
                }
            }
        }
        return result;
    }

    public void printElementsOccurringKTimes(int[] arr, int k) {
        elementsOccurringMoreThanNByK(arr, k).forEach(System.out::println);
    }

    private boolean incrementMatching(Pair[] p, int value) {
        for (Pair pair : p) {
            if (pair.count > 0 && pair.element == value) {
                pair.count++;
                return true;
            }
        }
        return false;
    }

    private boolean placeInFreeSlot(Pair[] p, int value) {
        for (Pair pair : p) {
            if (pair.count == 0) {
                pair.element = value;
                pair.count = 1;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 2, 1, 1, 2, 3, 3, 4, 5, 3, 1};
        FindElementsOccurringNByKTimesTetris fe = new FindElementsOccurringNByKTimesTetris();
        fe.printElementsOccurringKTimes(arr, 4);
    }
}
