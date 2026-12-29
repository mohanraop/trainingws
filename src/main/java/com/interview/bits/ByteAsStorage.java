package com.interview.bits;

/**
 * Packs a boolean array into a byte array (8 flags per byte) and reads it back.
 * O(n) time, n/8 bytes of space.
 */
public class ByteAsStorage {

    void useByteAsBoolean(boolean[] visited) {
        byte[] bytes = new byte[(visited.length + 7) / 8];
        for (int i = 0; i < visited.length; i++) {
            int row = i / 8;
            int col = i % 8;
            if (visited[i]) {
                bytes[row] |= (byte) (1 << col);
            } else {
                bytes[row] &= (byte) ~(1 << col);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < visited.length; i++) {
            sb.append((bytes[i / 8] & 1 << (i % 8)) != 0 ? "True " : "False ");
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        boolean[] visited = {true, false, true, true, false};
        new ByteAsStorage().useByteAsBoolean(visited);
    }
}
