package com.interview.random;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Shuffle deck of cards
 * 150 qs 18.2
 * Fisher-Yates: swap each position i (from the end) with a uniformly random position in [0, i].
 * Every permutation is equally likely. O(n) time, O(1) space.
 */
public class ShuffleArray {

	public void shuffle(int[] arr) {
		for (int i = arr.length - 1; i > 0; i--) {
			int random = ThreadLocalRandom.current().nextInt(i + 1);
			swap(arr, random, i);
		}
	}

	private void swap(int[] arr, int a, int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
		new ShuffleArray().shuffle(arr);
		System.out.println(Arrays.toString(arr));
	}
}
