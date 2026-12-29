package com.corejava.jdk17.extendedSwitch;

import com.corejava.jdk17.sealedClassInterface.SealedClass;
import com.corejava.jdk17.sealedClassInterface.Test1;
import com.corejava.jdk17.sealedClassInterface.Test2;
import com.corejava.jdk17.sealedClassInterface.Test3;
import com.corejava.jdk17.sealedClassInterface.Test4;
import com.corejava.jdk17.sealedClassInterface.Test5;

/**
 * Java 21 pattern matching for switch: type patterns over a sealed hierarchy (exhaustive, so no {@code default}),
 * {@code case null}, guarded patterns ({@code when}) and record deconstruction patterns.
 */
public class NewSwitch {

    sealed interface Shape permits Circle, Rectangle {}

    record Circle(double radius) implements Shape {}

    record Rectangle(double width, double height) implements Shape {}

    public static void main(String[] args) {
        test(new Test1());
        test(new Test5()); // a subclass of the non-sealed Test2
        test(new Test4());
        test(null);

        System.out.println(area(new Circle(1)));
        System.out.println(area(new Rectangle(2, 3)));
        System.out.println(describe(new Rectangle(2, 2)));
    }

    public static void test(SealedClass sc) {
        switch (sc) {
            case null -> System.out.println("null SealedClass");
            case Test1 test1 -> test1.print();
            case Test2 test2 -> test2.print();
            case Test4 test4 -> test4.print(); // must precede Test3, which dominates it
            case Test3 test3 -> test3.print();
        }
    }

    static double area(Shape shape) {
        return switch (shape) {
            case Circle(double r) -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
        };
    }

    static String describe(Shape shape) {
        return switch (shape) {
            case Rectangle(double w, double h) when w == h -> "square of side " + w;
            case Rectangle r -> "rectangle " + r.width() + "x" + r.height();
            case Circle c -> "circle of radius " + c.radius();
        };
    }
}
