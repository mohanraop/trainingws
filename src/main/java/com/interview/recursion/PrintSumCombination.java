package com.interview.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Date 07/10/2015
 * @author mohan rao
 *
 * Given an input and total print all combinations with repetitions in this input
 * which sums to given total.
 * e.g
 * input - {2,3,5}
 * total - 10
 *
 * Output
 * [2,2,2,2,2],
 * [2,2,3,3],
 * [2,3,5],
 * [5,5]]
 *
 * Backtracking: either take candidates[pos] again or move on to the next candidate. Candidates are sorted so
 * the search stops as soon as the current candidate is larger than the remaining target.
 * Reference
 * https://leetcode.com/problems/combination-sum/
 */
public class PrintSumCombination {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> rr = new ArrayList<>();
        if (candidates.length == 0) {
            return rr;
        }
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        if (sorted[0] <= 0) {
            throw new IllegalArgumentException("Candidates must be positive");
        }
        combinationSumUtil(sorted, target, new ArrayList<>(), rr, 0);
        return rr;
    }

    private void combinationSumUtil(int[] candidates, int target, List<Integer> r, List<List<Integer>> rr, int pos) {
        if (target == 0) {
            rr.add(new ArrayList<>(r));
            return;
        }
        if (pos == candidates.length || candidates[pos] > target) {
            return;
        }

        r.add(candidates[pos]);
        combinationSumUtil(candidates, target - candidates[pos], r, rr, pos);
        r.removeLast();

        combinationSumUtil(candidates, target, r, rr, pos + 1);
    }

    public static void main(String[] args) {
        int[] input = {2,3,5};
        PrintSumCombination psc = new PrintSumCombination();
        List<List<Integer>> result = psc.combinationSum(input, 10);
        result.forEach(r -> {
            r.forEach(r1 -> System.out.print(r1 + " "));
            System.out.println();
        });
    }
}
