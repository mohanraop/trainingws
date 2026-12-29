package com.interview.dynamic;

/**
 * Minimum cost to travel from station 0 to the last station. ticket[i][j] (i < j) is the cost of a
 * direct ticket from station i to station j; trains only go forward.
 * <p>
 * T[j] is the min cost to reach station j; T1[j] is the station we arrive at j from.
 * Time O(n^2), space O(n).
 * <p>
 * http://www.geeksforgeeks.org/find-the-minimum-cost-to-reach-a-destination-where-every-station-is-connected-in-one-direction/
 */
public class MinimumCostTrainTicket {

    public int minCost(int[][] ticket) {
        if (ticket == null || ticket.length == 0 || ticket.length != ticket[0].length) {
            throw new IllegalArgumentException("ticket must be a non empty square matrix");
        }
        int n = ticket.length;
        int[] T = new int[n];
        int[] T1 = new int[n];
        T1[0] = -1;
        //initially every station is reached with a direct ticket from station 0
        for (int i = 1; i < n; i++) {
            T[i] = ticket[0][i];
            T1[i] = 0;
        }

        for (int i = 1; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (T[j] > T[i] + ticket[i][j]) {
                    T[j] = T[i] + ticket[i][j];
                    T1[j] = i;
                }
            }
        }

        //printing actual stations (from destination back to the start)
        StringBuilder sb = new StringBuilder();
        for (int i = n - 1; i != -1; i = T1[i]) {
            sb.append(i).append(' ');
        }
        System.out.println(sb);
        return T[n - 1];
    }

    public static void main(String[] args) {
        int[][] input = {{0, 15, 80, 90},
                         {-1, 0, 40, 50},
                         {-1, -1, 0, 70},
                         {-1, -1, -1, 0}};
        MinimumCostTrainTicket mctt = new MinimumCostTrainTicket();
        System.out.println(mctt.minCost(input));
    }
}
