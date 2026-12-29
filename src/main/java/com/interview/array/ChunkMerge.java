package com.interview.array;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Given a list of lists where each list is sorted, produce one sorted list.
 *
 * Two approaches:
 * 1) {@link #mergeUsingHeap} - k-way merge with a min-heap holding the head of every chunk.
 *    Time O(N log k), space O(k) besides the output.
 * 2) {@link #mergeChunksOfDifferentSize} - copy all chunks into one list and merge sort over chunk
 *    boundaries (each chunk is already a sorted run). Time O(N log k), space O(N).
 *
 * Test cases
 * One or more lists are empty
 * All elements in one list are smaller than all elements in another list
 */
public class ChunkMerge {

    /** Current value of a chunk and the index of the next element to read from it. */
    private record HeapEntry(int val, int chunk, int nextIndex) {
    }

    public List<Integer> mergeUsingHeap(List<List<Integer>> chunks) {
        List<Integer> result = new ArrayList<>();
        PriorityQueue<HeapEntry> queue = new PriorityQueue<>((a, b) -> Integer.compare(a.val(), b.val()));
        //add first element of every non-empty chunk into queue
        for (int i = 0; i < chunks.size(); i++) {
            if (!chunks.get(i).isEmpty()) {
                queue.add(new HeapEntry(chunks.get(i).getFirst(), i, 1));
            }
        }

        while (!queue.isEmpty()) {
            HeapEntry entry = queue.poll();
            result.add(entry.val());
            List<Integer> chunk = chunks.get(entry.chunk());
            if (entry.nextIndex() < chunk.size()) {
                queue.add(new HeapEntry(chunk.get(entry.nextIndex()), entry.chunk(), entry.nextIndex() + 1));
            }
        }
        return result;
    }

    public List<Integer> mergeChunksOfDifferentSize(List<List<Integer>> chunks) {
        //sum[i] is the offset in the combined list at which chunk i starts.
        int[] sum = new int[chunks.size() + 1];
        for (int i = 1; i < sum.length; i++) {
            sum[i] = sum[i - 1] + chunks.get(i - 1).size();
        }

        List<Integer> result = new ArrayList<>(sum[chunks.size()]);
        chunks.forEach(result::addAll);
        mergeSort(result, 0, chunks.size() - 1, sum);
        return result;
    }

    private void mergeSort(List<Integer> result, int start, int end, int[] sum) {
        if (start >= end) {
            return;
        }
        int mid = (start + end) >>> 1;
        mergeSort(result, start, mid, sum);
        mergeSort(result, mid + 1, end, sum);
        sortedMerge(result, start, mid, end, sum);
    }

    /**
     * Merges the sorted runs made of chunks [start..mid] and [mid+1..end].
     */
    private void sortedMerge(List<Integer> result, int start, int mid, int end, int[] sum) {
        int i = sum[start];
        int j = sum[mid + 1];
        List<Integer> temp = new ArrayList<>(sum[end + 1] - sum[start]);
        while (i < sum[mid + 1] && j < sum[end + 1]) {
            if (result.get(i) <= result.get(j)) {
                temp.add(result.get(i++));
            } else {
                temp.add(result.get(j++));
            }
        }
        while (i < sum[mid + 1]) {
            temp.add(result.get(i++));
        }
        while (j < sum[end + 1]) {
            temp.add(result.get(j++));
        }
        int index = sum[start];
        for (int k : temp) {
            result.set(index++, k);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> chunks = List.of(
                List.of(1, 5, 6, 9, 21),
                List.of(4, 6, 11, 14),
                List.of(-1, 0, 7),
                List.of(),
                List.of(-4, -2, 11, 14, 18),
                List.of(2, 6),
                List.of(-5, -2, 1, 5, 7, 11, 14),
                List.of(-6, -1, 0, 15, 17, 22, 24));

        ChunkMerge cm = new ChunkMerge();
        List<Integer> result = cm.mergeChunksOfDifferentSize(chunks);
        System.out.println(result.size());
        System.out.println(result);
        System.out.println(cm.mergeUsingHeap(chunks));
    }
}
