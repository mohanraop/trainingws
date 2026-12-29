package com.interview.number;

/**
 * Babylonian method for calculating square root: repeatedly replace the estimate with the average of the
 * estimate and num / estimate until the two agree to within 0.01. Converges quadratically.
 */
public class SquareRoot {

    double findRoot(int num){
        if(num < 0){
            throw new IllegalArgumentException("Square root of a negative number");
        }
        if(num == 0){
            return 0;
        }
        double start =0;
        double end = num;
        while(Math.abs(start - end) > 0.01){
            end = (start + end)/2;
            start = num/end;
        }
        
        return end;
    }
    
    public static void main(String[] args){
        SquareRoot sr = new SquareRoot();
        System.out.println(sr.findRoot(144));
    }
}
