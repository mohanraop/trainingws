package com.interview.array;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Stable marriage problem solved with the Gale-Shapley algorithm.
 *
 * Input format: priority has 2n rows. Rows 0..n-1 are the grooms; each lists brides (numbered n..2n-1) from most
 * to least preferred. Rows n..2n-1 are the brides; each lists grooms (numbered 0..n-1) from most to least preferred.
 * The result maps every groom to his bride (a number in n..2n-1).
 *
 * Every free groom proposes to the next bride on his list. A free bride accepts; an engaged bride switches only if
 * she prefers the new suitor, and her previous groom becomes free again. Each groom proposes to each bride at most
 * once, so the algorithm terminates with a stable matching.
 *
 * Time complexity O(n^2)
 * Space complexity O(n^2) for the bride ranking table
 *
 * http://www.geeksforgeeks.org/stable-marriage-problem/
 */
public class StableMarriageProblem {

    public int[] findPair(int[][] priority) {
        int pair = priority[0].length;
        //rank[b][g] - position of groom g in bride b's list; lower is better. Makes comparisons O(1).
        int[][] rank = new int[pair][pair];
        for (int b = 0; b < pair; b++) {
            for (int position = 0; position < pair; position++) {
                rank[b][priority[pair + b][position]] = position;
            }
        }

        int[] groomToBride = new int[pair];
        int[] brideToGroom = new int[pair];
        int[] nextProposal = new int[pair];
        Arrays.fill(groomToBride, -1);
        Arrays.fill(brideToGroom, -1);

        Deque<Integer> freeGrooms = new ArrayDeque<>();
        for (int g = 0; g < pair; g++) {
            freeGrooms.offerLast(g);
        }
        while (!freeGrooms.isEmpty()) {
            int groom = freeGrooms.pollFirst();
            int bride = priority[groom][nextProposal[groom]++];
            int b = bride - pair;
            int currentGroom = brideToGroom[b];
            if (currentGroom == -1) {
                engage(groom, bride, pair, groomToBride, brideToGroom);
            } else if (rank[b][groom] < rank[b][currentGroom]) {
                groomToBride[currentGroom] = -1;
                freeGrooms.offerLast(currentGroom);
                engage(groom, bride, pair, groomToBride, brideToGroom);
            } else {
                freeGrooms.offerFirst(groom);
            }
        }
        return groomToBride;
    }

    private void engage(int groom, int bride, int pair, int[] groomToBride, int[] brideToGroom) {
        groomToBride[groom] = bride;
        brideToGroom[bride - pair] = groom;
    }

    public static void main(String[] args) {
        int[][] priority = {{5, 4, 7, 6},
                            {4, 5, 6, 7},
                            {5, 4, 6, 7},
                            {5, 4, 7, 6},
                            {0, 1, 2, 3},
                            {0, 1, 3, 2},
                            {0, 3, 1, 2},
                            {0, 1, 2, 3}};
        StableMarriageProblem smp = new StableMarriageProblem();
        int[] result = smp.findPair(priority);
        for (int i = 0; i < result.length; i++) {
            System.out.println(i + " " + result[i]);
        }
    }
}
