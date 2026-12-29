package com.interview.array;

import java.util.ArrayList;
import java.util.List;

/**
 * Tug of war: divide a set of n integers into two subsets of sizes n/2 and n - n/2 such that the difference of
 * their sums is as small as possible.
 *
 * Backtracking over every combination of n/2 elements for the first team.
 *
 * Time complexity O(C(n, n/2) * n)
 * Space complexity O(n)
 *
 * http://www.geeksforgeeks.org/tug-of-war/
 */
public class TugOfWar {

    /** Best result found so far during one search; a fresh instance is used per call so calls do not interfere. */
    private static final class Search {
        private final int[] arr;
        private final long total;
        private long minDifference = Long.MAX_VALUE;
        private List<Integer> bestTeam = List.of();

        Search(int[] arr, long total) {
            this.arr = arr;
            this.total = total;
        }

        void combinationUtil(int k, int start, long sum, List<Integer> team) {
            if (team.size() == k) {
                //difference between the two teams: |sum - (total - sum)|
                long difference = Math.abs(2 * sum - total);
                if (difference < minDifference) {
                    minDifference = difference;
                    bestTeam = List.copyOf(team);
                }
                return;
            }
            //stop early when not enough elements are left to fill the team.
            for (int i = start; i <= arr.length - (k - team.size()); i++) {
                team.add(arr[i]);
                combinationUtil(k, i + 1, sum + arr[i], team);
                team.removeLast();
            }
        }
    }

    /**
     * @return the minimum possible difference between the sums of the two teams.
     */
    public int findMind(int[] arr) {
        return (int) search(arr).minDifference;
    }

    /**
     * @return the members of one of the two teams in an optimal split.
     */
    public List<Integer> findTeam(int[] arr) {
        return search(arr).bestTeam;
    }

    private Search search(int[] arr) {
        long total = 0;
        for (int value : arr) {
            total += value;
        }
        Search search = new Search(arr, total);
        search.combinationUtil(arr.length / 2, 0, 0, new ArrayList<>());
        return search;
    }

    public static void main(String[] args) {
        TugOfWar tow = new TugOfWar();
        int[] arr = {23, 45, 34, 12, 11, 98, 99, 4, 189, 1, 7, 19, 105, 201};
        System.out.println(tow.findTeam(arr));
        System.out.println(tow.findMind(arr));
    }
}
