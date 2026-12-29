package com.corejava.ds.search;

import java.util.List;
import java.util.Scanner;

/** Linear search with a stream. O(n) time. */
public class LinearSearch {
    final List<Integer> li = List.of(5, 1, 6, 2, 7, 3, 8, 4, 9);

    public void search(int input) {
        if (li.stream().anyMatch(i -> i == input)) {
            System.out.println("input element found");
        } else {
            System.out.println("input element not found");
        }
    }

    public static void main(String[] args) {
        LinearSearch ls = new LinearSearch();
        ls.li.forEach(System.out::println);
        System.out.println("enter element to search:");
        try (Scanner s = new Scanner(System.in)) {
            ls.search(s.nextInt());
        }
    }
}
