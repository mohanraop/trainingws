package com.interview.misc;

import java.util.Arrays;

/**
 * Date 03/26/2016
 * @author mohan rao
 * 
 * Given a reader which only reads 4 characters at a time, implement read(buf, n) which may be called multiple
 * times. Characters read by read4 but not consumed by a call are kept in a small circular buffer for the next call.
 * Time complexity O(n) per call, space complexity O(1).
 *
 * Reference
 * Read N Characters Given Read4 II
 * https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/
 */

class Read4 {
    int read4(char[] buff) {
        buff[0] = 'a';
        buff[1] = 'b';
        buff[2] = 'c';
        buff[3] = 'd';
        return 4;
    }
}

public class Read4Function extends Read4{

    /** Fixed capacity circular buffer of characters. */
    private static final class Queue {
        private final char[] data;
        private int head; // next position to poll
        private int tail; // next position to offer
        private int count;

        Queue(int size) {
            data = new char[size];
        }

        boolean isEmpty() {
            return count == 0;
        }

        void offer(char b) {
            data[tail] = b;
            tail = (tail + 1) % data.length;
            count++;
        }

        char poll() {
            char d = data[head];
            head = (head + 1) % data.length;
            count--;
            return d;
        }
    }

    private final Queue queue;
    public Read4Function() {
        queue = new Queue(4);
    }

    public int read(char[] buf, int n) {
        int r = 0;
        while (!queue.isEmpty() && r < n) {
            buf[r++] = queue.poll();
        }

        if (r == n) {
            return r;
        }
        int index;
        int readSize;
        char[] input = new char[4];
        do {
            readSize = read4(input);
            index = 0;
            while(r < n && index < readSize) {
                buf[r++] = input[index++];
            }
        } while (readSize == 4 && r < n);

        while (index < readSize) {
            queue.offer(input[index++]);
        }
        return r;
    }

    public static void main(String[] args) {
        Read4Function rf = new Read4Function();
        char[] buff = new char[10];
        int size = rf.read(buff, 2);
        System.out.print(size);
        System.out.println(Arrays.toString(buff));
        size = rf.read(buff, 1);
        System.out.print(size);
        System.out.println(Arrays.toString(buff));
        size = rf.read(buff, 1);
        System.out.print(size);
        System.out.println(Arrays.toString(buff));
    }
}
