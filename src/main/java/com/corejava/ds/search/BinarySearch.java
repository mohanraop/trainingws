package com.corejava.ds.search;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

/** Iterative and recursive binary search over a sorted list. O(log n) time. */
public class BinarySearch {
    // binary search needs sorted input
    final List<Integer> li = Stream.of(5, 1, 6, 2, 7, 3, 8, 4, 9).sorted().toList();

    public boolean search(int input) {
        int left = 0;
        int right = li.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = li.get(mid);
            if (value == input) {
                return true;
            }
            if (value > input) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return false;
    }

    public boolean recursiveSearch(int left, int right, int input) {
        if (left > right) {
            return false;
        }
        int mid = left + (right - left) / 2;
        int value = li.get(mid);
        if (value == input) {
            return true;
        }
        return value < input
                ? recursiveSearch(mid + 1, right, input)
                : recursiveSearch(left, mid - 1, input);
    }

    public static void main(String[] args) {
        BinarySearch bs = new BinarySearch();
        bs.li.forEach(System.out::println);
        System.out.println("enter element to search:");
        try (Scanner s = new Scanner(System.in)) {
            int input = s.nextInt();
            boolean iterative = bs.search(input);
            boolean recursive = bs.recursiveSearch(0, bs.li.size() - 1, input);
            System.out.println("iterative: " + (iterative ? "input element found" : "input element not found"));
            System.out.println("recursive: " + (recursive ? "input element found" : "input element not found"));
        }
    }
}
