package com.interview.misc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Date 10/10/2016
 * @author mohan rao
 *
 * Given a nested list of integers represented as a string, implement a parser to deserialize it.
 * Each element is either an integer, or a list -- whose elements may also be integers or other lists.
 * <p>
 * A stack holds the enclosing lists: '[' starts a new list, ']' closes the current one and attaches it to its
 * parent, ',' ends a number. Time and space complexity O(n).
 *
 * https://leetcode.com/problems/mini-parser/
 */
public class IntegerListParser {

    public NestedInteger deserialize(String s) {
        Deque<NestedInteger> stack = new ArrayDeque<>();
        NestedInteger current = null;
        StringBuilder number = new StringBuilder();
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '[' -> {
                    if (current != null) {
                        stack.push(current);
                    }
                    current = new NestedInteger();
                }
                case ']' -> {
                    addNumber(current, number);
                    if (!stack.isEmpty()) {
                        NestedInteger parent = stack.pop();
                        parent.add(current);
                        current = parent;
                    }
                }
                case ',' -> addNumber(current, number);
                default -> number.append(ch);
            }
        }
        if (!number.isEmpty()) {
            // the whole input was a single integer
            return new NestedInteger(Integer.parseInt(number.toString()));
        }
        return current;
    }

    private void addNumber(NestedInteger current, StringBuilder number) {
        if (!number.isEmpty()) {
            current.add(new NestedInteger(Integer.parseInt(number.toString())));
            number.setLength(0);
        }
    }

    public String serialize(NestedInteger nestedInteger) {
        StringBuilder result = new StringBuilder();
        serialize(nestedInteger, result);
        return result.toString();
    }

    private void serialize(NestedInteger nestedInteger, StringBuilder result) {
        if (nestedInteger.isInteger()) {
            result.append(nestedInteger.getInteger());
            return;
        }
        result.append('[');
        boolean isFirst = true;
        for (NestedInteger ni : nestedInteger.getList()) {
            if (!isFirst) {
                result.append(',');
            }
            isFirst = false;
            serialize(ni, result);
        }
        result.append(']');
    }

    public static void main(String[] args) {
        IntegerListParser integerListParser = new IntegerListParser();
        String[] inputs = {"123", "[]", "[123]", "[123,41]", "[123,41,[1]]", "[123,41,[[[]]]]",
                "[123,41,[[[],[]]],[],[]]", "[123,41,[[[121,41,[1]],[2]]],[2],[4]]",
                "[123,41,[[1,2,[],[]]],[],[],[[1],[3]]]", "[-1,[-23]]"};
        for (String input : inputs) {
            System.out.println(integerListParser.serialize(integerListParser.deserialize(input)));
        }
    }

    static class NestedInteger {
        private final List<NestedInteger> nestedInteger = new ArrayList<>();
        private Integer val;

        public NestedInteger() {
        }

        public NestedInteger(int value) {
            this.val = value;
        }

        public boolean isInteger() {
            return val != null;
        }

        public Integer getInteger() {
            return val;
        }

        public void setInteger(int value) {
            this.val = value;
        }

        public void add(NestedInteger ni) {
            this.nestedInteger.add(ni);
        }

        public List<NestedInteger> getList() {
            return val != null ? null : nestedInteger;
        }
    }
}
