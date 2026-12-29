package com.interview.number;

import java.util.ArrayList;
import java.util.List;

/**
 * Print all unique partitions of an integer, each in non-increasing order, by recursively choosing the next
 * part no larger than the previous one.
 * <p>
 * http://www.geeksforgeeks.org/generate-unique-partitions-of-an-integer/
 * Test cases:
 * 0 or negative number
 */
public class UniquePartitionOfInteger {

    public void partition(int n){
        List<Integer> result = new ArrayList<>();
        partition(n,n,result);
    }
    
    private void partition(int n, int max,List<Integer> result){
        if(n < 0){
            return ;
        }
        if(n == 0){
            result.forEach(i -> System.out.print(i + " "));
            System.out.println();
            return;
        }
        for(int i=Math.min(n, max); i > 0; i--){
            result.add(i);
            partition(n-i,i, result);
            result.removeLast();
        }
    }
    
    public static void main(String[] args){
        UniquePartitionOfInteger upi = new UniquePartitionOfInteger();
        upi.partition(12);
    }
}
