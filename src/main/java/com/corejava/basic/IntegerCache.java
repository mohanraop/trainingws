package com.corejava.basic;

/**
 * Autoboxing uses {@code Integer.valueOf}, which caches -128..127, so {@code ==} is only "equal" inside that range.
 * Always compare boxed values with {@code equals}.
 */
public class IntegerCache {
    @SuppressWarnings({"removal", "deprecation", "NumberEquality"})
    public static void main(String[] args) {
        Integer i1 = 124;
        Integer i2 = 124;
        Integer i3 = 138;
        Integer i4 = 138;
        Integer i5 = new Integer(124); // explicit constructor never uses the cache (deprecated for removal)
        System.out.println("i1 and i2 are " + (i1 == i2 ? "" : "not ") + "equal");   // equal: cached
        System.out.println("i1 and i5 are " + (i1 == i5 ? "" : "not ") + "equal");   // not equal: new object
        System.out.println("i3 and i4 are " + (i3 == i4 ? "" : "not ") + "equal");   // not equal: outside cache
        System.out.println("i3.equals(i4): " + i3.equals(i4));                        // true
    }
}
