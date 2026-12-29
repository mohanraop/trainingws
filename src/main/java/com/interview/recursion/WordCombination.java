package com.interview.recursion;

import java.util.List;

/**
 * Date 07/20/2015
 * @author mohan rao
 *
 * Given a list of list of Strings. Print cartesian product of lists.
 * input -> {"Hello", "World"} , {"Game"}, {"Go","Home"}
 * output ->
 * Hello Game Go
 * Hello Game Home
 * World Game Go
 * World Game Home
 *
 * Time complexity O(product of list sizes * number of lists), space complexity O(number of lists).
 */
public class WordCombination {

    public void printCombinations(List<List<String>> input) {
        int[] result = new int[input.size()];
        print(input,result, 0);
    }

    private void print(List<List<String>> input, int[] result, int pos) {

        if(pos == result.length){
            for (int i = 0; i < input.size(); i++) {
                System.out.print(input.get(i).get(result[i]) + " ");
            }
            System.out.println();
            return;
        }

        for(int i=0; i < input.get(pos).size(); i++){
            result[pos] = i;
            print(input,result, pos+1);

        }
    }

    public static void main(String[] args){
        List<List<String>> input = List.of(
                List.of("quick", "slow"),
                List.of("brown", "red"),
                List.of("fox", "dog"));

        WordCombination wc = new WordCombination();
        wc.printCombinations(input);

    }
}
