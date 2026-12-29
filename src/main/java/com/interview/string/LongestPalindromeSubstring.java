package com.interview.string;

/**
 * Date 07/29/2015
 * @author mohan rao
 *
 * Given a string find the length of the longest palindromic substring in this string.
 * Three approaches: expand around center O(n^2), dynamic programming O(n^2) and Manacher's algorithm O(n).
 *
 * References
 * http://www.geeksforgeeks.org/longest-palindrome-substring-set-1/
 * http://www.geeksforgeeks.org/longest-palindromic-substring-set-2/
 * http://articles.leetcode.com/2011/11/longest-palindromic-substring-part-ii.html
 * http://www.akalin.cx/longest-palindrome-linear-time
 * http://tarokuriyama.com/projects/palindrome2.php
 */
public class LongestPalindromeSubstring {

    /**
     * Expand around every center (both odd and even length). Time O(n^2), space O(1).
     */
    public int longestPalindromeSubstringEasy(char[] arr) {
        int longest = 0;
        for (int i = 0; i < arr.length; i++) {
            longest = Math.max(longest, expand(arr, i, i));     // odd length, centered at i
            longest = Math.max(longest, expand(arr, i, i + 1)); // even length, centered between i and i + 1
        }
        return longest;
    }

    private int expand(char[] arr, int x, int y) {
        while (x >= 0 && y < arr.length && arr[x] == arr[y]) {
            x--;
            y++;
        }
        return y - x - 1;
    }

    /**
     * Linear time Manacher's algorithm to find longest palindromic substring.
     * There are 4 cases to handle
     * Case 1 : Right side palindrome is totally contained under current palindrome. In this case do not consider this as center.
     * Case 2 : Current palindrome is proper suffix of input. Terminate the loop in this case. No better palindrom will be found on right.
     * Case 3 : Right side palindrome is proper suffix and its corresponding left side palindrome is proper prefix of current palindrome. Make largest such point as
     * next center.
     * Case 4 : Right side palindrome is proper suffix but its left corresponding palindrome is be beyond current palindrome. Do not consider this
     * as center because it will not extend at all.
     *
     * To handle even size palindromes replace input string with one containing $ between every input character and in start and end.
     */
    public int longestPalindromicSubstringLinear(char[] input) {
        int index = 0;
        //preprocess the input to convert it into type abc -> $a$b$c$ to handle even length case.
        //Total size will be 2*n + 1 of this new array.
        char[] newInput = new char[2*input.length + 1];
        for(int i=0; i < newInput.length; i++) {
            if(i % 2 != 0) {
                newInput[i] = input[index++];
            } else {
                newInput[i] = '$';
            }
        }

        //create temporary array for holding largest palindrome at every point. There are 2*n + 1 such points.
        int[] T = new int[newInput.length];
        int start = 0;
        int end = 0;
        //here i is the center.
        for(int i=0; i < newInput.length; ) {
            //expand around i. See how far we can go.
            while(start >0 && end < newInput.length-1 && newInput[start-1] == newInput[end+1]) {
                start--;
                end++;
            }
            //set the longest value of palindrome around center i at T[i]
            T[i] = end - start + 1;

            //this is case 2. Current palindrome is proper suffix of input. No need to proceed. Just break out of loop.
            if(end == T.length -1) {
                break;
            }
            //Mark newCenter to be either end or end + 1 depending on if we dealing with even or old number input.
            int newCenter = end + (i%2 ==0 ? 1 : 0);

            for(int j = i + 1; j <= end; j++) {

                //i - (j - i) is left mirror. Its possible left mirror might go beyond current center palindrome. So take minimum
                //of either left side palindrome or distance of j to end.
                T[j] = Math.min(T[i - (j - i)], 2 * (end - j) + 1);
                //Only proceed if we get case 3. This check is to make sure we do not pick j as new center for case 1 or case 4
                //As soon as we find a center lets break out of this inner while loop.
                if(j + T[i - (j - i)]/2 == end) {
                    newCenter = j;
                    break;
                }
            }
            //make i as newCenter. Set right and left to atleast the value we already know should be matching based of left side palindrome.
            i = newCenter;
            end = i + T[i]/2;
            start = i - T[i]/2;
        }

        //find the max palindrome in T. T[i]/2 is the palindrome length in terms of the original input.
        int max = 0;
        for (int t : T) {
            max = Math.max(max, t / 2);
        }
        return max;
    }

    /**
     * Dynamic programming: T[i][j] is true if str[i..j] is a palindrome. Time O(n^2), space O(n^2).
     */
    public int longestPalindromeDynamic(char[] str) {
        if (str.length == 0) {
            return 0;
        }
        boolean[][] T = new boolean[str.length][str.length];
        for (int i = 0; i < T.length; i++) {
            T[i][i] = true;
        }
        int max = 1;
        for (int l = 2; l <= str.length; l++) {
            for (int i = 0; i + l <= str.length; i++) {
                int j = i + l - 1;
                if (str[i] == str[j] && (l == 2 || T[i + 1][j - 1])) {
                    T[i][j] = true;
                    max = l;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        LongestPalindromeSubstring lps = new LongestPalindromeSubstring();
        System.out.println(lps.longestPalindromicSubstringLinear("abba".toCharArray()));
        System.out.println(lps.longestPalindromicSubstringLinear("abbababba".toCharArray()));
        System.out.println(lps.longestPalindromicSubstringLinear("babcbaabcbaccba".toCharArray()));
        System.out.println(lps.longestPalindromicSubstringLinear("cdbabcbabdab".toCharArray()));
    }

}
