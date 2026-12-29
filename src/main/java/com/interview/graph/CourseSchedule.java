package com.interview.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Date 03/01/2016
 * @author mohan rao
 *
 * There are a total of n courses you have to take, labeled from 0 to n - 1.
 * Some courses may have prerequisites, for example to take course 0 you have to first take course 1, which is expressed as a pair: [0,1]
 * Given the total number of courses and a list of prerequisite pairs, return the ordering of courses you should take to finish all courses.
 * There may be multiple correct orders, you just need to return one of them. If it is impossible to finish all courses, return an empty array.
 *
 * Uses DFS based topological sort; a back edge (vertex still on the DFS path) means a cycle.
 *
 * Time complexity O(V + E)
 * Space complexity O(V + E)
 *
 * https://leetcode.com/problems/course-schedule-ii/
 */
public class CourseSchedule {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        boolean[] used = new boolean[numCourses];
        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        //edge prerequisite -> course
        for (int[] tuple : prerequisites) {
            graph.get(tuple[1]).add(tuple[0]);
        }
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] dfs = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (topSort(i, graph, used, stack, dfs)) {
                return new int[0];
            }
        }

        int[] output = new int[numCourses];
        int index = 0;
        while (!stack.isEmpty()) {
            output[index++] = stack.pollFirst();
        }

        return output;
    }

    /**
     * @return true if a cycle is found
     */
    private boolean topSort(int course, List<List<Integer>> graph, boolean[] used, Deque<Integer> stack, boolean[] dfs) {
        if (used[course]) {
            return false;
        }
        if (dfs[course]) {
            return true;
        }
        dfs[course] = true;
        for (int adj : graph.get(course)) {
            if (topSort(adj, graph, used, stack, dfs)) {
                return true;
            }
        }
        dfs[course] = false;
        used[course] = true;
        stack.offerFirst(course);
        return false;
    }
}
