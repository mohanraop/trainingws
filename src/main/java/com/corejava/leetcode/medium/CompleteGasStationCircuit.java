package com.corejava.leetcode.medium;

/** LeetCode 134: gas station circuit. Brute-force simulation O(n^2) and the one-pass greedy O(n). */
public class CompleteGasStationCircuit {

    public static void main(String[] args) {
        CompleteGasStationCircuit stationCircuit = new CompleteGasStationCircuit();
        int[][][] cases = {
                {{1, 2, 3, 4, 5}, {3, 4, 5, 1, 2}}, // 3
                {{2, 3, 4}, {3, 4, 3}},             // -1
                {{5, 1, 2, 3, 4}, {4, 4, 1, 5, 1}}, // 4
        };
        for (int[][] c : cases) {
            System.out.println("Start station = " + stationCircuit.canCompleteCircuit(c[0], c[1])
                    + " (greedy: " + stationCircuit.canCompleteCircuitAccepted(c[0], c[1]) + ")");
        }
    }

    /** Simulates the trip from every start station. O(n^2) time. */
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        for (int start = 0; start < n; start++) {
            long tank = 0;
            int travelled = 0;
            while (travelled < n) {
                int station = (start + travelled) % n;
                tank += gas[station] - cost[station];
                if (tank < 0) {
                    break;
                }
                travelled++;
            }
            if (travelled == n) {
                return start;
            }
        }
        return -1;
    }

    /**
     * Greedy: if total gas >= total cost a solution exists, and it is the station right after the last point
     * where the running tank went negative (no station inside a failed stretch can be a valid start). O(n).
     */
    public int canCompleteCircuitAccepted(int[] gas, int[] cost) {
        long totalSurplus = 0;
        long tank = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalSurplus += diff;
            tank += diff;
            if (tank < 0) {
                tank = 0;
                start = i + 1;
            }
        }
        return totalSurplus < 0 ? -1 : start;
    }
}

/*
You have a car with an unlimited gas tank and it costs cost[i] of gas to travel from the ith station to its next (i + 1)th station. You begin the journey with an empty tank at one of the gas stations.

Given two integer arrays gas and cost, return the starting gas station's index if you can travel around the circuit once in the clockwise direction, otherwise return -1. If there exists a solution, it is guaranteed to be unique



Example 1:

Input: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
Output: 3
Explanation:
Start at station 3 (index 3) and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
Travel to station 4. Your tank = 4 - 1 + 5 = 8
Travel to station 0. Your tank = 8 - 2 + 1 = 7
Travel to station 1. Your tank = 7 - 3 + 2 = 6
Travel to station 2. Your tank = 6 - 4 + 3 = 5
Travel to station 3. The cost is 5. Your gas is just enough to travel back to station 3.
Therefore, return 3 as the starting index.
Example 2:

Input: gas = [2,3,4], cost = [3,4,3]
Output: -1
Explanation:
You can't start at station 0 or 1, as there is not enough gas to travel to the next station.
Let's start at station 2 and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
Travel to station 0. Your tank = 4 - 3 + 2 = 3
Travel to station 1. Your tank = 3 - 3 + 3 = 3
You cannot travel back to station 2, as it requires 4 unit of gas but you only have 3.
Therefore, you can't travel around the circuit once no matter where you start.


Constraints:

n == gas.length == cost.length
1 <= n <= 10^5
0 <= gas[i], cost[i] <= 10^4
 */
