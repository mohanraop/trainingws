package com.interview.string;

/**
 * Date 09/25/2014
 * @author mohan rao
 *
 * Rabin Karp algorithm for substring matching.
 * <p>
 * A polynomial rolling hash (base {@value #BASE}, modulo the prime {@value #MOD}) of every window of the text
 * is compared with the hash of the pattern; only on a hash match are the characters compared.
 * Removing the leading character and appending the next one updates the hash in O(1).
 * <p>
 * Time complexity O(n + m) expected, O(n * m) worst case (many hash collisions).
 * Space complexity O(1)
 *
 * References
 * https://en.wikipedia.org/wiki/Rabin%E2%80%93Karp_algorithm
 */
public class RabinKarpSearch {

    private static final long BASE = 256;
    private static final long MOD = 1_000_000_007L;

    /**
     * Returns the index of the first occurrence of {@code pattern} in {@code text}, or -1 if it does not occur.
     */
    public int patternSearch(char[] text, char[] pattern) {
        int m = pattern.length;
        int n = text.length;
        if (m > n) {
            return -1;
        }
        // BASE^(m-1) % MOD, the weight of the leading character of a window
        long leadingWeight = 1;
        for (int i = 1; i < m; i++) {
            leadingWeight = leadingWeight * BASE % MOD;
        }
        long patternHash = createHash(pattern, m);
        long textHash = createHash(text, m);
        for (int i = 0; ; i++) {
            if (patternHash == textHash && checkEqual(text, i, pattern)) {
                return i;
            }
            if (i + m >= n) {
                return -1;
            }
            textHash = recalculateHash(textHash, text[i], text[i + m], leadingWeight);
        }
    }

    private long recalculateHash(long oldHash, char oldChar, char newChar, long leadingWeight) {
        long hash = Math.floorMod(oldHash - oldChar * leadingWeight, MOD);
        return (hash * BASE + newChar) % MOD;
    }

    private long createHash(char[] str, int length) {
        long hash = 0;
        for (int i = 0; i < length; i++) {
            hash = (hash * BASE + str[i]) % MOD;
        }
        return hash;
    }

    private boolean checkEqual(char[] text, int start, char[] pattern) {
        for (int j = 0; j < pattern.length; j++) {
            if (text[start + j] != pattern[j]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        RabinKarpSearch rks = new RabinKarpSearch();
        System.out.println(rks.patternSearch("mohanrao".toCharArray(), "sharrao".toCharArray()));
        System.out.println(rks.patternSearch("mohanrao".toCharArray(), "rao".toCharArray()));
        System.out.println(rks.patternSearch("mohanrao".toCharArray(), "shas".toCharArray()));
        System.out.println(rks.patternSearch("mohanrao".toCharArray(), "usha".toCharArray()));
        System.out.println(rks.patternSearch("mohanrao".toCharArray(), "Tus".toCharArray()));
        System.out.println(rks.patternSearch("rao".toCharArray(), "mohanrao".toCharArray()));
    }
}
