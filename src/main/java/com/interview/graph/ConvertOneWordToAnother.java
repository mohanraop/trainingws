package com.interview.graph;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * 150s qs 18.10
 * Given two words of equal length in dictionary convert one word to another one letter at a time
 * in such a way that all intermediate words are in the dictionary.
 * BFS over words, so the printed path (target back to source) is a shortest one.
 *
 * Time complexity - O(N * L * 26) where N is dictionary size and L is word length
 */
public class ConvertOneWordToAnother {

    public void convert(String word1, String word2, Set<String> dict) {

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        Map<String, String> parentMap = new HashMap<>();
        queue.add(word1);
        visited.add(word1);
        boolean found = false;
        while (!queue.isEmpty()) {
            String word = queue.poll();
            if (word.equals(word2)) {
                found = true;
                break;
            }
            for (int i = 0; i < word.length(); i++) {
                for (int ch = 'a'; ch <= 'z'; ch++) {
                    String newWord = replace(word, i, (char) ch);
                    //visited.add returns false if the word was already seen
                    if (dict.contains(newWord) && visited.add(newWord)) {
                        parentMap.put(newWord, word);
                        queue.add(newWord);
                    }
                }
            }
        }
        if (!found) {
            System.out.println("No transformation from " + word1 + " to " + word2);
            return;
        }
        String word = word2;
        while(word != null){
            System.out.println(word);
            word = parentMap.get(word);
        }

    }

    public String replace(String newWord, int pos, char ch) {
        char[] chars = newWord.toCharArray();
        chars[pos] = ch;
        return new String(chars);
    }

    
    public static void main(String[] args){
        Set<String> dictionary = Set.of("cat", "pat", "pit", "pid", "did");
        ConvertOneWordToAnother cow = new ConvertOneWordToAnother();
        cow.convert("cat", "did", dictionary);
    }
}
