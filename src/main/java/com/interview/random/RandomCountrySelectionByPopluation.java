package com.interview.random;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Pick an index with probability proportional to its weight (population): build prefix sums, draw a uniform
 * value in [1, total] and binary search for the first prefix sum >= that value.
 * O(n) preprocessing, O(log n) per lookup.
 */
public class RandomCountrySelectionByPopluation {

	public int getRandom(int[] arr) {
		if (arr.length == 0) {
			throw new IllegalArgumentException("no countries to choose from");
		}
		long[] sum = new long[arr.length]; // long: populations can add up past Integer.MAX_VALUE
		long running = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < 0) {
				throw new IllegalArgumentException("population cannot be negative");
			}
			running += arr[i];
			sum[i] = running;
		}
		if (running == 0) {
			throw new IllegalArgumentException("total population is zero");
		}
		long ran = ThreadLocalRandom.current().nextLong(1, running + 1);

		int low = 0;
		int high = arr.length - 1;
		while (low < high) {
			int mid = low + (high - low) / 2;
			if (sum[mid] >= ran) {
				high = mid;
			} else {
				low = mid + 1;
			}
		}
		return low;
	}

	public static void main(String[] args) {
		RandomCountrySelectionByPopluation rcsp = new RandomCountrySelectionByPopluation();
		int[] arr = {5, 5, 2, 3, 7, 1};
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 10; i++) {
			sb.append(rcsp.getRandom(arr));
		}
		System.out.println(sb);
	}
}
