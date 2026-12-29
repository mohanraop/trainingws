package com.interview.graph;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Date 10/31/2016
 * @author mohan rao
 *
 * Equations are given in the format A / B = k, where A and B are variables represented as strings, and k is a real number (floating point number).
 * Given some queries, return the answers. If the answer does not exist, return -1.0.
 *
 * Solution
 * Initialize a ratio matrix from the equations (NaN = unknown), then run Floyd Warshall
 * (intermediate vertex k in the outermost loop) to derive the ratio between every connected pair.
 *
 * Time complexity O(n * n * n) + O(m)
 * where n is total number of strings in equations and m is total number of queries
 *
 * Reference
 * https://leetcode.com/problems/evaluate-division/
 */
public class EvaluateDivison {
    public double[] calcEquation(String[][] equations, double[] values, String[][] queries) {
        Map<String, Integer> index = new HashMap<>();
        int count = 0;
        for (String[] equation : equations) {
            for (String variable : equation) {
                if (!index.containsKey(variable)) {
                    index.put(variable, count++);
                }
            }
        }

        //NaN marks an unknown ratio (-1 cannot be used as a sentinel since it is a valid ratio)
        double[][] graph = new double[count][count];
        for (double[] row : graph) {
            Arrays.fill(row, Double.NaN);
        }

        for (int i = 0; i < equations.length; i++) {
            String first = equations[i][0];
            String second = equations[i][1];
            int i1 = index.get(first);
            int i2 = index.get(second);
            graph[i1][i1] = graph[i2][i2] = 1.0;
            graph[i1][i2] = values[i];
            graph[i2][i1] = 1/values[i];
        }

        //Floyd Warshall: k must be the outermost loop, otherwise paths needing several
        //intermediate variables can be missed
        for (int k = 0; k < count; k++) {
            for (int i = 0; i < count; i++) {
                if (Double.isNaN(graph[i][k])) {
                    continue;
                }
                for (int j = 0; j < count; j++) {
                    if (Double.isNaN(graph[i][j]) && !Double.isNaN(graph[k][j])) {
                        graph[i][j] = graph[i][k] * graph[k][j];
                    }
                }
            }
        }

        double[] result = new double[queries.length];
        for (int i = 0; i < queries.length; i++) {
            String first = queries[i][0];
            String second = queries[i][1];
            Integer i1 = index.get(first);
            Integer i2 = index.get(second);
            double answer = (i1 == null || i2 == null) ? Double.NaN : graph[i1][i2];
            result[i] = Double.isNaN(answer) ? -1.0 : answer;
        }

        return result;
    }
}
