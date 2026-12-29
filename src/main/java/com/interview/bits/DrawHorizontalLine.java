package com.interview.bits;

/**
 * Exercise 5.8 150qs
 * The screen is a byte array, 8 pixels per byte, width pixels per row (width divisible by 8).
 * Draw a horizontal line from (x1, y) to (x2, y). draw sets one pixel at a time (O(x2 - x1));
 * drawFaster sets whole bytes in the middle and masks only the two partial end bytes.
 */
public class DrawHorizontalLine {

    public void draw(byte[] screen, int width, int x1, int x2, int y) {
        int pos1 = y * width + x1;
        int pos2 = y * width + x2;
        for (int pos = pos1; pos <= pos2; pos++) {
            screen[pos / 8] = (byte) (screen[pos / 8] | 1 << (pos % 8));
        }
        printScreen(screen, width);
    }

    public void drawFaster(byte[] screen, int width, int x1, int x2, int y) {
        int pos1 = y * width + x1;
        int pos2 = y * width + x2;
        int row1 = pos1 / 8;
        int col1 = pos1 % 8;
        int row2 = pos2 / 8;
        int col2 = pos2 % 8;
        int startMask = ~((1 << col1) - 1) & 0xFF;
        int endMask = (1 << (col2 + 1)) - 1;
        if (row1 == row2) {
            // both ends in the same byte: only the bits from col1 to col2
            screen[row1] = (byte) (screen[row1] | (startMask & endMask));
        } else {
            screen[row1] = (byte) (screen[row1] | startMask);
            screen[row2] = (byte) (screen[row2] | endMask);
            for (int row = row1 + 1; row < row2; row++) {
                screen[row] = (byte) 0xFF;
            }
        }
        printScreen(screen, width);
    }

    private void printScreen(byte[] screen, int width) {
        int w = width / 8;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < screen.length; i++) {
            if (i % w == 0) {
                sb.append('\n');
            }
            for (int j = 0; j < 8; j++) {
                sb.append((screen[i] & 1 << j) != 0 ? '*' : '+');
            }
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        DrawHorizontalLine dwl = new DrawHorizontalLine();
        dwl.drawFaster(new byte[9], 24, 1, 22, 1);
        dwl.drawFaster(new byte[9], 24, 1, 3, 1);
        dwl.draw(new byte[9], 24, 1, 3, 1);
    }
}
