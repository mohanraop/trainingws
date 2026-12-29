package com.interview.number;

/**
 * Given a sorted array, tell whether it contains three elements forming an arithmetic progression.
 * For every middle element, two pointers walk outwards looking for a[j] + a[k] == 2 * a[i].
 * <p>
 * Time complexity O(n^2), space complexity O(1).
 * <p>
 * http://www.geeksforgeeks.org/length-of-the-longest-arithmatic-progression-in-a-sorted-array/
 */
public class ArithemeticProgressionExists {

    public boolean exists(int[] input){
        for(int i=1; i < input.length-1; i++){
            int j = i-1;
            int k = i+1;
            long twiceMiddle = 2L * input[i];
            while(j >=0 && k < input.length){
                long sum = (long) input[j] + input[k];
                if(twiceMiddle == sum){
                    return true;
                }else if(twiceMiddle > sum){
                    k++;
                }else{
                    j--;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int input[] = {1,3,6,7,10,11,15};
        ArithemeticProgressionExists ape = new ArithemeticProgressionExists();
        System.out.println(ape.exists(input));
    }
}
