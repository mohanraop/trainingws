package com.interview.misc;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Interview puzzle: what happens when a HashMap key is mutated after insertion?
 * <p>
 * The entry was stored in the bucket for hash("key"). After the mutation, get() looks in the bucket for
 * hash("abc") and does not find it, so the program prints {@code null}, and the entry can no longer be reached
 * by lookup. The lesson: hashCode/equals of map keys must not change, i.e. use immutable keys.
 */
public class HashMapEqualHashcode {
    String key;

    @Override
    public int hashCode() {
        return Objects.hashCode(key);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof HashMapEqualHashcode other && Objects.equals(key, other.key);
    }

    public static void main(String[] args) {
        HashMapEqualHashcode h = new HashMapEqualHashcode();
        h.key = "key";
        Map<HashMapEqualHashcode, Integer> map = new HashMap<>();
        map.put(h, 123);
        h.key = "abc"; // mutating the key after insertion
        System.out.println(map.get(h)); // what is the output? null
    }
}

/*
console.log('a');
settimeout(()=>console.log('b'),0);
-----
-----
-----
-----
console.log('c')

    acb--1
    */

