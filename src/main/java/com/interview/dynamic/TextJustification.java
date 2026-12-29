package com.interview.dynamic;

/**
 * Date 05/07/2015
 * @author tusrao
 *
 * Video link - https://youtu.be/RORuwHiblPc
 *
 * Given a sequence of words, and a limit on the number of characters that can be put
 * in one line (line width). Put line breaks in the given sequence such that the
 * lines are printed neatly
 *
 * Solution:
 * Badness - We define badness has square of empty spaces in every line. So 2 empty space
 * on one line gets penalized as 4 (2^2) while 1 each empty space on 2 lines gets
 * penalized as 2(1 + 1). So we prefer 1 empty space on different lines over 2 empty space on
 * one line.
 *
 * For every range i,j(words from i to j) find the cost of putting them on one line. If words
 * from i to j cannot fit in one line cost will be infinite. Cost is calculated as square of
 * empty space left in line after fitting words from i to j.
 *
 * Then apply this formula to get places where words need to be going on new line.
 * minCost[i] = minCost[j] + cost[i][j-1]
 * Above formula will try every value of j from i to len and see which one gives minimum
 * cost to split words from i to len.
 *
 * Space complexity is O(n^2)
 * Time complexity is O(n^2)
 *
 * References:
 * http://www.geeksforgeeks.org/dynamic-programming-set-18-word-wrap/
 */
public class TextJustification {

    private static final long INF = Long.MAX_VALUE;

    public String justify(String[] words, int width) {
        int n = words.length;
        if (n == 0) {
            return "";
        }
        for (String word : words) {
            if (word.length() > width) {
                throw new IllegalArgumentException("Word '" + word + "' is longer than line width " + width);
            }
        }

        //cost[i][j] is the cost of putting words i to j in one line, INF if they don't fit.
        //long avoids overflow when squaring large widths.
        long[][] cost = new long[n][n];
        for (int i = 0; i < n; i++) {
            long spaceLeft = width - words[i].length();
            cost[i][i] = spaceLeft * spaceLeft;
            for (int j = i + 1; j < n; j++) {
                spaceLeft = spaceLeft - words[j].length() - 1;
                cost[i][j] = spaceLeft < 0 ? INF : spaceLeft * spaceLeft;
            }
        }

        //minCost from i to len is found by trying
        //j between i to len and checking which
        //one has min value
        long[] minCost = new long[n];
        int[] result = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            minCost[i] = cost[i][n - 1];
            result[i] = n;
            for (int j = n - 1; j > i; j--) {
                if (cost[i][j - 1] == INF) {
                    continue;
                }
                if (minCost[i] > minCost[j] + cost[i][j - 1]) {
                    minCost[i] = minCost[j] + cost[i][j - 1];
                    result[i] = j;
                }
            }
        }

        System.out.println("Minimum cost is " + minCost[0]);
        System.out.println();
        //finally put all words with new line added in
        //string builder and return it.
        StringBuilder builder = new StringBuilder();
        int i = 0;
        int j;
        do {
            j = result[i];
            for (int k = i; k < j; k++) {
                builder.append(words[k]).append(' ');
            }
            builder.append('\n');
            i = j;
        } while (j < n);

        return builder.toString();
    }

    public static void main(String[] args) {
        String[] words1 = {"mohan", "likes", "to", "write", "code", "at", "free", "time"};
        TextJustification awl = new TextJustification();
        System.out.println(awl.justify(words1, 12));
    }
}
