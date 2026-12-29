package com.interview.tree;

/**
 * Date 08/21/2014
 * @author tusrao
 * 
 * Video link - https://youtu.be/ZBHKZF5w4YU
 *
 * A segment tree is a tree data structure for storing intervals, or segments. It allows 
 * for faster querying (e.g sum or min) in these intervals.
 * Write a program to support these operations for sum
 * createSegmentTree(int arr[]) - create segment tree
 * query(int segment[], int startRange, int endRange) - query in this range
 * 
 * Similar segment trees can be created for min or max.
 * 
 * Time complexity to create segment tree is O(n)
 * Space complexity of segment tree is O(n) (at most 4n entries)
 * Time complexity to search/update in segment tree is O(logn)
 *
 * References
 * http://www.geeksforgeeks.org/segment-tree-set-1-sum-of-given-range/
 * http://www.geeksforgeeks.org/segment-tree-set-1-range-minimum-query/
 */
public class SegmentTree {

    public int[] createTree(int[] input, Operation operation){
        if(input.length == 0){
            return new int[0];
        }
        //size is 2 * (next power of 2 >= n) - 1, computed with integer math to avoid floating point rounding
        int nextPowerOfTwo = input.length == 1 ? 1 : Integer.highestOneBit(input.length - 1) << 1;
        int[] segmentTree = new int[2 * nextPowerOfTwo - 1];
        constructTree(segmentTree,input,0,input.length-1,0, operation);
        return segmentTree;
    }
    
    private void constructTree(int[] segmentTree, int[] input, int low, int high, int pos, Operation operation){
        if(low == high){
            segmentTree[pos] = input[low];
            return;
        }
        int mid = low + (high - low)/2;
        constructTree(segmentTree,input,low,mid,2*pos+1, operation);
        constructTree(segmentTree,input,mid+1,high,2*pos+2, operation);
        segmentTree[pos] = operation.perform(segmentTree[2*pos+1], segmentTree[2*pos+2]);
    }
    
    public int rangeQuery(int[] segmentTree, int qlow, int qhigh, int len, Operation operation){
        if(qlow < 0 || qhigh >= len || qlow > qhigh){
            throw new IllegalArgumentException("Invalid range [" + qlow + ", " + qhigh + "] for length " + len);
        }
        return rangeQuery(segmentTree,0,len-1,qlow,qhigh,0, operation);
    }
    
    /**
     * Assumes [qlow, qhigh] overlaps [low, high]. Only recurses into halves that overlap the query,
     * so no identity value is needed (returning 0 for a non-overlapping half would break min queries).
     */
    private int rangeQuery(int[] segmentTree, int low, int high, int qlow, int qhigh, int pos, Operation operation){
        if(qlow <= low && qhigh >= high){
            return segmentTree[pos];
        }
        int mid = low + (high - low)/2;
        if(qhigh <= mid){
            return rangeQuery(segmentTree,low,mid,qlow,qhigh,2*pos+1, operation);
        }
        if(qlow > mid){
            return rangeQuery(segmentTree,mid+1,high,qlow,qhigh,2*pos+2, operation);
        }
        return operation.perform(rangeQuery(segmentTree,low,mid,qlow,qhigh,2*pos+1, operation),
                rangeQuery(segmentTree,mid+1,high,qlow,qhigh,2*pos+2, operation));
    }
    
    public void updateValueForSumOperation(int[] input, int[] segmentTree, int newVal, int index){
        int diff = newVal - input[index];
        input[index] = newVal;
        updateVal(segmentTree,0,input.length-1,diff,index,0);
    }
    
    private void updateVal(int[] segmentTree, int low, int high, int diff, int index, int pos){
        if(index < low || index > high){
            return;
        }
        segmentTree[pos] += diff;
        if(low >= high){
            return;
        }
        int mid = low + (high - low)/2;
        updateVal(segmentTree,low,mid,diff,index,2*pos+1);
        updateVal(segmentTree,mid+1,high,diff,index,2*pos+2);
    }
    
    public static void main(String[] args){
        int[] input = {1,3,5,7,9,11};
        SegmentTree st = new SegmentTree();
        Operation sumOp = new SumOperation();
        Operation minOp = new MinOperation();
        int[] result = st.createTree(input, sumOp);
        for(int v : result){
            System.out.print(v + " ");
        }
        System.out.println();
        System.out.println("sum[1,3] = " + st.rangeQuery(result, 1, 3, input.length, sumOp));

        int[] input1 = {3,4,2,1,6,-1};
        int[] result1 = st.createTree(input1, minOp);
        for(int v : result1){
            System.out.print(v + " ");
        }
        System.out.println();
        System.out.println("min[0,1] = " + st.rangeQuery(result1, 0, 1, input1.length, minOp));
        System.out.println("min[1,4] = " + st.rangeQuery(result1, 1, 4, input1.length, minOp));
        
        st.updateValueForSumOperation(input, result,0 , 0);
        for(int v : result){
            System.out.print(v + " ");
        }
        System.out.println();
    }
}

/**
 * Provides interface to perform operations on range queue like sum or min 
 */
interface Operation{
    int perform(int a, int b);
}

class SumOperation implements Operation{

    @Override
    public int perform(int a, int b) {
        return a+b;
    }
}

class MinOperation implements Operation{
    @Override
    public int perform(int a, int b){
        return Math.min(a,b);
    }
}

