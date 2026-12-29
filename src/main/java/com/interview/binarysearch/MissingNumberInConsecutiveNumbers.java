package com.interview.binarysearch;

/**
 * Find the single missing number in a sorted run of consecutive numbers: binary search for the first index i
 * where arr[i] != arr[0] + i. O(log n).
 */
public class MissingNumberInConsecutiveNumbers {

    public Integer findMissing(int arr[]){
    
        int lowNum = arr[0];
        int low = 0;
        int high = arr.length -1;
        while(low <= high){
            int middle = (low + high) >>> 1;
            if(arr[middle] == (middle+1 + lowNum) && middle-1 >=0 && arr[middle-1] == (middle + lowNum-1)){
                return middle + lowNum;
            }
            else if((middle + lowNum) == arr[middle]){
                low = middle+1;
            }else {
                high = middle-1;
            }
        }
        return null;
    }
    
    public static void main(String args[]){
        int arr[] = {3,4,5,6,7,8,9,10,11,12};
        int arr1[] = {-5,-4,-3,-1,0,1,2,3};
        MissingNumberInConsecutiveNumbers mn = new MissingNumberInConsecutiveNumbers();
        System.out.println(mn.findMissing(arr));
        System.out.println(mn.findMissing(arr1));
    }
}
