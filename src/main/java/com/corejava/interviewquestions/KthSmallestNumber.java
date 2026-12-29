package com.corejava.interviewquestions;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * K-th smallest element of {@code arr[l..r]}:
 * <ul>
 *   <li>{@link #kthSmallest}: k passes of bubble sort that "sink" the smallest values to the front, O(k * n);</li>
 *   <li>{@link #kthSmallest2}: a max-heap holding the k smallest values seen so far, O(n log k).</li>
 * </ul>
 */
public class KthSmallestNumber {

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 20, 15};
        System.out.println(kthSmallest(arr.clone(), 0, 4, 1));          // 4
        System.out.println(kthSmallest(arr.clone(), 0, 4, 3));          // 10
        int[] arr1 = {7, 4, 4, 20, 15};
        System.out.println(kthSmallest2(arr1, 0, 4, 2));                // 4

        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
        for (int i : arr) {
            q.add(i);
        }
        System.out.println(q); // heap order, not sorted order
        while (!q.isEmpty()) {
            System.out.println(q.poll());
        }
    }

    private static void validate(int[] arr, int l, int r, int k) {
        if (l < 0 || r >= arr.length || l > r || k < 1 || k > r - l + 1) {
            throw new IllegalArgumentException("need 0 <= l <= r < length and 1 <= k <= r-l+1");
        }
    }

    /** Partially sorts {@code arr[l..r]} in place. */
    public static int kthSmallest(int[] arr, int l, int r, int k) {
        validate(arr, l, r, k);
        // pass p bubbles the p-th smallest value down to index l + p
        for (int p = 0; p < k; p++) {
            for (int j = r; j > l + p; j--) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }
            }
        }
        return arr[l + k - 1];
    }

    public static int kthSmallest2(int[] arr, int l, int r, int k) {
        validate(arr, l, r, k);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(k, Collections.reverseOrder());
        for (int i = l; i <= r; i++) {
            if (maxHeap.size() < k) {
                maxHeap.add(arr[i]);
            } else if (arr[i] < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.add(arr[i]);
            }
        }
        return maxHeap.peek();
    }
}
