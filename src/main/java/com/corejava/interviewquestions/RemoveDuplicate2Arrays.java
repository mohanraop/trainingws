package com.corejava.interviewquestions;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.IntStream;

/** Union of two arrays without duplicates, once with streams and once with two interleaved indices. O(n + m). */
public class RemoveDuplicate2Arrays {
    public static void main(String[] args) {
        int[] i = {1, 2, 3, 4};
        int[] j = {5, 3, 2, 8};

        // LinkedHashSet keeps first-seen order so the output is deterministic
        Set<Integer> finalList = new LinkedHashSet<>();
        IntStream.concat(Arrays.stream(i), Arrays.stream(j)).forEach(finalList::add);
        System.out.println(finalList);

        Set<Integer> afinalList = new LinkedHashSet<>();
        int id = 0, jd = 0;
        while (id < i.length || jd < j.length) {
            if (id < i.length) {
                afinalList.add(i[id++]);
            }
            if (jd < j.length) {
                afinalList.add(j[jd++]);
            }
        }
        System.out.println(afinalList);
    }
}
