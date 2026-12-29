package com.interview.number;

/**
 * Median of three numbers, three ways: nested comparisons, sign products, and XOR of the pairwise minimums
 * (for x <= y <= z the pairwise minimums are x, y, x, whose XOR is y).
 */
public class MedianOf3Number {

    public int median(int[] arr){
        int l = 0;
        int h = 2;
        int m =1;
        
        if(arr[m] >= arr[l]){
            if(arr[m] <= arr[h]){
                return arr[m];
            }else if(arr[l] >= arr[h]){
                return arr[l];
            }
        }else{
            if(arr[l] <= arr[h]){
                return arr[l];
            }else if(arr[m] >= arr[h]){
                return arr[m];
            }
        }
        return arr[h];
    }
    
    public int median2Comparison(int[] arr){
        int l = 0;
        int h = 2;
        int m =1;
        
        // compare() instead of subtraction: a difference (and the product of two differences) can overflow
        if(Integer.compare(arr[l], arr[m]) * Integer.compare(arr[h], arr[l]) >= 0){
            return arr[l];
        }else if(Integer.compare(arr[m], arr[l]) * Integer.compare(arr[h], arr[m]) >= 0){
            return arr[m];
        }else{
            return arr[h];
        }
    }
    
    public int medianXORMethod(int[] arr){
        int a = Math.min(arr[0], arr[1]);
        int b = Math.min(arr[1], arr[2]);
        int c = Math.min(arr[0], arr[2]);
        return a^b^c;
    }

    public static void main(String[] args){
        MedianOf3Number mn = new MedianOf3Number();
        int[] arr = {2,0,1};
        System.out.println(mn.medianXORMethod(arr));
    }
}
