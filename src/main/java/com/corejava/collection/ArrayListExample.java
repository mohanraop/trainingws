package com.corejava.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** {@code remove(int index)} vs {@code remove(Object)}, and type-checked views with {@link Collections#checkedList}. */
public class ArrayListExample {
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>(List.of(10, 3, 2, 1));
        System.out.println(integerList.add(5));
        System.out.println("Printing list");
        integerList.forEach(System.out::println);

        System.out.println("removing at index");
        System.out.println(integerList.remove(1));              // remove(int): removes element at index 1
        integerList.forEach(System.out::println);
        System.out.println("removing at Integer object");
        System.out.println(integerList.remove(Integer.valueOf(1))); // remove(Object): removes value 1
        integerList.forEach(System.out::println);

        // raw types on purpose: without generics the compiler cannot stop wrong element types
        List myList = new ArrayList(List.of("one", "two", "three", "four"));
        List chkList = Collections.checkedList(myList, String.class);
        System.out.println("Checked list content: " + chkList);
        myList.add(10); // the unchecked list accepts anything
        try {
            chkList.add(10); // the checked view rejects it at runtime
        } catch (ClassCastException e) {
            System.out.println("checkedList rejected Integer: " + e.getMessage());
        }
    }
}
