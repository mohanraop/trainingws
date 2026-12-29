package com.interview.playground;

import java.util.Random;

/**
 * Created by mohan_rao on 5/18/16.
 * A bound method reference such as {@code random::nextInt} evaluates (and null-checks) its receiver when the
 * reference is created, not when it is invoked: o2 keeps working after the field is set to null.
 */
public class TestInnerClass {

    private Random random;

    public Okay test() {
        return random::nextInt;
    }

    public void test1() {
        random = new Random();
        Okay o1 = test();
        System.out.println(o1.next());
        Okay o2 = test();
        random = null;
        System.out.println(o2.next()); // still uses the Random captured above
    }

    public static void main(String[] args) {
        new TestInnerClass().test1();
    }
}

interface Okay {
    int next();
}
