package com.interview.random;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Reservoir Sampling
 * 150qs 18.3
 * Keeps a uniform random sample of m elements from a stream seen once: element i (0-based) replaces a random
 * reservoir slot with probability m / (i + 1). O(n) time, O(m) space.
 */
public class SelectMRandomNumbersInStream {

	public int[] selectRandom(int[] arr, int m) {
		if (m < 0 || m > arr.length) {
			throw new IllegalArgumentException("m must be between 0 and " + arr.length);
		}
		int[] result = Arrays.copyOf(arr, m);
		for (int i = m; i < arr.length; i++) {
			int random = ThreadLocalRandom.current().nextInt(i + 1); // uniform in [0, i]
			if (random < m) {
				result[random] = arr[i];
			}
		}
		return result;
	}

	public static void main(String[] args) {
		SelectMRandomNumbersInStream srn = new SelectMRandomNumbersInStream();
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
		System.out.println(Arrays.toString(srn.selectRandom(arr, 5)));
	}
}
