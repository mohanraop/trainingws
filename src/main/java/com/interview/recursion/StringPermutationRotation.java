package com.interview.recursion;

/**
 * Prints all permutations of a string by swapping every character into the current position and recursing.
 * Duplicate characters produce duplicate permutations (see StringPermutation for the distinct version).
 * Time complexity O(n! * n), space complexity O(n).
 */
public class StringPermutationRotation {

    private void swap(char[] arr, int i, int j){
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] =temp;
    }
    
    public void permute(char[] str,int pos){
        if(pos == str.length){
            System.out.println(new String(str));
            return;
        }
        for(int i=pos; i < str.length; i++){
            swap(str,pos,i);
            permute(str,pos+1);
            swap(str,pos,i);
        }
    }
    
    public static void main(String[] args){
        String str = "ABC";
        StringPermutationRotation sp = new StringPermutationRotation();
        sp.permute(str.toCharArray(),0);
    }
}
