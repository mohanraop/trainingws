package com.interview.dynamic;

/**
 * Date 09/15/2014
 * @author tusrao
 *
 * Find maximum subsquare in a matrix made up of Xs and Os such that all four sides of subsquare are Xs. It does not matter what is inside
 * the subsquare. All 4 sides should be made up entirely of Xs
 *
 * e.g
 * 0 0 0 0 0 X         0,0  0,0  0,0  0,0  0,0  1,1
 * 0 X 0 X X X         0,0  1,1  0,0  1,1  1,2  2,3
 * 0 X 0 X 0 X         0,0  2,1  0,0  2,1  0,0  3,1
 * 0 X X X X X         0,0  3,1  1,2  3,3  1,4  4,5
 * 0 0 0 0 0 0         0,0  0,0  0,0  0,0  0,0  0,0
 *
 * Output of above program should be 3
 *
 * Solution
 * Have 2 more matrices, hori and ver.
 * Ver stores how far vertically (upwards) you can see Xs. Hori stores how far horizontally (leftwards) you can see Xs.
 * Once these are built look for biggest subsquare by getting min of hori and ver at each point and checking
 * if subsquare can be formed from value min to 1.
 *
 * Time O(n^3) in the worst case, space O(n^2).
 *
 * Test cases:
 * Matrix entirely made up of Xs
 * Matrix entirely made up of Os (answer 0)
 * Matrix with Xs and Os but maximum subsquare is length 1
 */
public class SubsquareSurrounedByXs {

    public int findSubSquare(char[][] input) {
        if (input.length == 0 || input[0].length == 0) {
            return 0;
        }
        int rows = input.length;
        int cols = input[0].length;
        int[][] ver = new int[rows][cols];
        int[][] hori = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (input[i][j] == 'X') {
                    ver[i][j] = (i == 0 ? 0 : ver[i - 1][j]) + 1;
                    hori[i][j] = (j == 0 ? 0 : hori[i][j - 1]) + 1;
                }
            }
        }

        //start iterating from bottom right corner and find min of hori or ver at every cell.
        //If this is greater than 1 then see if you can find a number k between this min and 1
        //such that the left side's ver and the top side's hori are both greater than or equal to k.
        int max = 0;
        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 0; j--) {
                if (ver[i][j] == 0) {
                    continue; //not an X
                }
                int k = Math.min(ver[i][j], hori[i][j]);
                //k == 1 is always valid since (i, j) itself is an X
                while (k > max && k > 1) {
                    if (ver[i][j - k + 1] >= k && hori[i - k + 1][j] >= k) {
                        break;
                    }
                    k--;
                }
                max = Math.max(max, k);
            }
        }

        return max;
    }

    public static void main(String[] args) {
        char[][] input = {{'X', 'O', 'O', 'O', 'O', 'O'},
                          {'O', 'O', 'O', 'O', 'O', 'O'},
                          {'X', 'X', 'X', 'X', 'O', 'O'},
                          {'X', 'X', 'X', 'X', 'X', 'O'},
                          {'X', 'O', 'O', 'X', 'X', 'O'},
                          {'X', 'O', 'X', 'X', 'X', 'O'}};

        char[][] input1 = {{'O', 'O', 'O', 'O', 'O', 'X'},
                           {'O', 'X', 'O', 'X', 'X', 'X'},
                           {'O', 'X', 'O', 'X', 'O', 'X'},
                           {'O', 'X', 'X', 'X', 'X', 'X'},
                           {'O', 'O', 'O', 'O', 'O', 'O'},
        };

        char[][] input2 = {{'O', 'O', 'X', 'O', 'X'},
                           {'O', 'X', 'X', 'O', 'X'},
                           {'O', 'X', 'O', 'X', 'X'},
                           {'X', 'X', 'X', 'X', 'X'},
                           {'O', 'X', 'X', 'X', 'O'},
        };

        SubsquareSurrounedByXs ss = new SubsquareSurrounedByXs();
        System.out.println(ss.findSubSquare(input));
        System.out.println(ss.findSubSquare(input1));
        System.out.println(ss.findSubSquare(input2));
        System.out.println(ss.findSubSquare(new char[][]{{'O', 'O'}, {'O', 'O'}}));
    }
}
