package com.interview.graph;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

enum Cell{
	SPACE,
	BLOCK,
	GUARD
}

record Point(int x, int y){
}

/**
 * @Date 07/05/2015
 * @author mohan rao
 *
 * Given a 2 D floor plan with empty space, block and multiple exits. Find distance of every empty space
 * from nearest exits in case of fire emergency.
 *
 * Idea is a multi-source BFS: put every exit in the queue with distance 0 and expand in all 4 directions.
 * BFS reaches every space first from its nearest exit, so each cell is visited only once.
 * Blocks and spaces that cannot reach any exit keep Integer.MAX_VALUE.
 *
 * Space complexity is O(n*m)
 * Time complexity is O(n*m)
 */
public class ShortestDistanceFromExit {

	private static final int[][] DIRECTIONS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

	public int[][] findShortest(Cell[][] input){
		int[][] distance = new int[input.length][];
		Queue<Point> q = new ArrayDeque<>();
		for(int i=0; i < input.length; i++){
			distance[i] = new int[input[i].length];
			Arrays.fill(distance[i], Integer.MAX_VALUE);
			for(int j =0; j < input[i].length; j++){
				//every exit is a BFS origin
				if(input[i][j] == Cell.GUARD){
					distance[i][j] = 0;
					q.offer(new Point(i, j));
				}
			}
		}

		while(!q.isEmpty()){
			Point p = q.poll();
			for(int[] d : DIRECTIONS){
				int x = p.x() + d[0];
				int y = p.y() + d[1];
				if(x >= 0 && x < input.length && y >= 0 && y < input[x].length
						&& input[x][y] == Cell.SPACE && distance[x][y] == Integer.MAX_VALUE){
					distance[x][y] = distance[p.x()][p.y()] + 1;
					q.offer(new Point(x, y));
				}
			}
		}
		return distance;
	}

	public static void main(String[] args){
		ShortestDistanceFromExit sdg = new ShortestDistanceFromExit();
		Cell[][] input = {{Cell.SPACE, Cell.SPACE, Cell.BLOCK, Cell.BLOCK},
						  {Cell.SPACE, Cell.SPACE, Cell.GUARD, Cell.SPACE},
						  {Cell.SPACE, Cell.SPACE, Cell.BLOCK, Cell.SPACE},
						  {Cell.SPACE, Cell.GUARD, Cell.BLOCK, Cell.SPACE}
						 };
		int[][] result = sdg.findShortest(input);
		for(int[] row : result) {
			for(int d : row){
				System.out.print(d + " ");
			}
			System.out.println();
		}
	}
}
