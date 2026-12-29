package com.interview.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Date 02/20/2016
 * @author mohan rao
 *
 * Given nxn board place n queen on this board so that they dont attack each other. One solution is to find
 * any placement of queens which do not attack each other. Other solution is to find all placements of queen
 * on the board.
 *
 * Backtracking row by row. Occupied columns and diagonals are tracked in boolean arrays so checking whether
 * a square is safe is O(1) (diagonal row - col is shifted by n - 1 to be non-negative).
 *
 * Time complexity O(n!)
 * Space complexity O(n)
 */
public class NQueenProblem {

    record Position(int row, int col) {
    }

    /** Columns and diagonals currently under attack. */
    private static final class Board {
        final boolean[] cols;
        final boolean[] diagonals;     // row - col + n - 1
        final boolean[] antiDiagonals; // row + col
        final int n;

        Board(int n) {
            this.n = n;
            cols = new boolean[n];
            diagonals = new boolean[2 * n];
            antiDiagonals = new boolean[2 * n];
        }

        boolean isSafe(int row, int col) {
            return !cols[col] && !diagonals[row - col + n - 1] && !antiDiagonals[row + col];
        }

        void set(int row, int col, boolean value) {
            cols[col] = value;
            diagonals[row - col + n - 1] = value;
            antiDiagonals[row + col] = value;
        }
    }

    public Position[] solveNQueenOneSolution(int n) {
        Position[] positions = new Position[n];
        boolean hasSolution = solveNQueenOneSolutionUtil(n, 0, positions, new Board(n));
        return hasSolution ? positions : new Position[0];
    }

    private boolean solveNQueenOneSolutionUtil(int n, int row, Position[] positions, Board board) {
        if (n == row) {
            return true;
        }
        for (int col = 0; col < n; col++) {
            if (board.isSafe(row, col)) {
                board.set(row, col, true);
                positions[row] = new Position(row, col);
                if (solveNQueenOneSolutionUtil(n, row + 1, positions, board)) {
                    return true;
                }
                board.set(row, col, false);
            }
        }
        return false;
    }

    /*
     * Solution for https://leetcode.com/problems/n-queens/
     */
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        solve(0, new Position[n], result, n, new Board(n));
        return result;
    }

    public void solve(int current, Position[] positions, List<List<String>> result, int n) {
        Board board = new Board(n);
        for (int row = 0; row < current; row++) {
            board.set(positions[row].row(), positions[row].col(), true);
        }
        solve(current, positions, result, n, board);
    }

    private void solve(int current, Position[] positions, List<List<String>> result, int n, Board board) {
        if (n == current) {
            List<String> oneResult = new ArrayList<>(n);
            char[] line = new char[n];
            for (Position p : positions) {
                Arrays.fill(line, '.');
                line[p.col()] = 'Q';
                oneResult.add(new String(line));
            }
            result.add(oneResult);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (board.isSafe(current, col)) {
                board.set(current, col, true);
                positions[current] = new Position(current, col);
                solve(current + 1, positions, result, n, board);
                board.set(current, col, false);
            }
        }
    }

    public static void main(String[] args) {
        NQueenProblem s = new NQueenProblem();
        Position[] positions = s.solveNQueenOneSolution(6);
        Arrays.stream(positions).forEach(position -> System.out.println(position.row() + " " + position.col()));
        System.out.println("Solutions for 8 queens: " + s.solveNQueens(8).size());
    }
}
