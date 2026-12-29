package com.interview.misc;

import java.util.ArrayList;
import java.util.List;

/**
 * All prime numbers less than n, by trial division of every odd candidate by the primes found so far.
 * Only primes up to sqrt(candidate) need to be tried.
 * <p>
 * Time complexity O(n * sqrt(n) / log(n)), space complexity O(number of primes).
 */
public class PrimeNumbersBeforeN {

    public List<Integer> primeNumbers(int n) {
        List<Integer> result = new ArrayList<>();
        if (n <= 2) {
            return result;
        }
        result.add(2);
        for (int i = 3; i < n && i > 0; i += 2) { // i > 0 guards against overflow near Integer.MAX_VALUE
            if (isPrime(i, result)) {
                result.add(i);
            }
        }
        return result;
    }

    private boolean isPrime(int candidate, List<Integer> primes) {
        for (int prime : primes) {
            if ((long) prime * prime > candidate) {
                return true;
            }
            if (candidate % prime == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        PrimeNumbersBeforeN pnb = new PrimeNumbersBeforeN();
        System.out.println(pnb.primeNumbers(150));
    }
}
