package com.corejava.jdk17.sealedClassInterface;

/**
 * A sealed class lists every permitted direct subclass; each must be final, sealed or non-sealed.
 * It is abstract so a switch over Test1/Test2/Test3 is exhaustive without a {@code default} branch.
 */
public abstract sealed class SealedClass
        permits Test1, Test2, Test3 {

    public void print() {
        System.out.println("sealed class Frame");
    }
}
