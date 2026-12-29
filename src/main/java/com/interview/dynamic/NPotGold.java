package com.interview.dynamic;

/**
 * N pots of gold in a line; two players alternately take a pot from either end. Find the best
 * total each player can get when both play optimally.
 * <p>
 * moves[i][j].first/second is the best the player to move / the other player gets from pots i..j,
 * and moves[i][j].pick is the pot index the player to move should take. Time O(n^2), space O(n^2).
 * <p>
 * http://www.glassdoor.com/Interview/N-pots-each-with-some-number-of-gold-coins-are-arranged-in-a-line-You-are-playing-a-game-against-another-player-You-tak-QTN_350584.htm
 * @author tusrao
 * @author Z. Berkay Celik
 */
public class NPotGold {

    static class Pair {
        int first;
        int second;
        int pick;

        @Override
        public String toString() {
            return first + " " + second + " " + pick;
        }
    }

    public Pair[][] findMoves(int[] pots) {

        Pair[][] moves = new Pair[pots.length][pots.length];

        for (int i = 0; i < moves.length; i++) {
            for (int j = 0; j < moves[i].length; j++) {
                moves[i][j] = new Pair();
            }
        }

        for (int i = 0; i < pots.length; i++) {
            moves[i][i].first = pots[i];
            //to track the sequence of moves
            moves[i][i].pick = i;
        }

        for (int l = 2; l <= pots.length; l++) {
            for (int i = 0; i <= pots.length - l; i++) {
                int j = i + l - 1;
                if (pots[i] + moves[i + 1][j].second > moves[i][j - 1].second + pots[j]) {
                    moves[i][j].first = pots[i] + moves[i + 1][j].second;
                    moves[i][j].second = moves[i + 1][j].first;
                    moves[i][j].pick = i;
                } else {
                    moves[i][j].first = pots[j] + moves[i][j - 1].second;
                    moves[i][j].second = moves[i][j - 1].first;
                    moves[i][j].pick = j;
                }
            }
        }

        return moves;
    }

    //prints the sequence of values and indexes
    public void printSequence(int[] pots, Pair[][] moves) {
        int i = 0;
        int j = pots.length - 1;
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < pots.length; k++) {
            int step = moves[i][j].pick;
            //this is the value of pick and its index
            sb.append("value: ").append(pots[step]).append(" index: ").append(step).append(' ');
            if (step <= i) {
                i = i + 1;
            } else {
                j = j - 1;
            }
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        NPotGold npg = new NPotGold();
        int[] pots = {3, 1, 5, 6, 2, 9, 3};
        Pair[][] moves = npg.findMoves(pots);
        for (Pair[] row : moves) {
            StringBuilder sb = new StringBuilder();
            for (Pair p : row) {
                sb.append(p).append("  ");
            }
            System.out.println(sb);
        }
        System.out.println("The moves by first player and second player:");
        npg.printSequence(pots, moves);
    }
}
