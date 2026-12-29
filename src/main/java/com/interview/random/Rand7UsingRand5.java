package com.interview.random;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Uniform rand7() from a uniform rand5(): two rand5() calls give a uniform value in [1, 25]; values above 21 are
 * rejected and retried, leaving 21 equally likely outcomes that map 3-to-1 onto [1, 7].
 * Expected 25/21 * 2 ≈ 2.4 rand5() calls per result.
 */
public class Rand7UsingRand5 {

	public int rand7() {
		int r;
		do {
			r = (rand5() - 1) * 5 + rand5();
		} while (r > 21); // ignore [22, 25]
		return (r % 7) + 1;
	}

	/** Uniform in [1, 5]. (Math.ceil(Math.random() * 5) could return 0 when Math.random() is 0.0.) */
	private int rand5() {
		return ThreadLocalRandom.current().nextInt(1, 6);
	}

	public static void main(String[] args) {
		Rand7UsingRand5 rr = new Rand7UsingRand5();
		int[] histogram = new int[8];
		for (int i = 0; i < 70_000; i++) {
			histogram[rr.rand7()]++;
		}
		for (int v = 1; v <= 7; v++) {
			System.out.println(v + ": " + histogram[v]); // each about 10,000
		}
	}
}
