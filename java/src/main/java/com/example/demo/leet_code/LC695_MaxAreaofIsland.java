/**
 * 695. Max Area of Island
Medium
Topics
premium lock icon
Companies
You are given an m x n binary matrix grid. An island is a group of 1's (representing land) connected 4-directionally (horizontal or vertical.) You may assume all four edges of the grid are surrounded by water.

The area of an island is the number of cells with a value 1 in the island.

Return the maximum area of an island in grid. If there is no island, return 0.

 

Example 1:


Input: grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],[0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]
Output: 6
Explanation: The answer is not 11, because the island must be connected 4-directionally.
Example 2:

Input: grid = [[0,0,0,0,0,0,0,0]]
Output: 0
 

Constraints:

m == grid.length
n == grid[i].length
1 <= m, n <= 50
grid[i][j] is either 0 or 1.
 

 */




package com.example.demo.leet_code;

import java.util.LinkedList;
import java.util.Queue;

public class LC695_MaxAreaofIsland {

	public static void main(String[] args) {
		int[][] grid = new int[][]{
				{0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0}, 
				{0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, 
				{0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0}, 
				{0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0}, 
				{0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0}, 
				{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0}, 
				{0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, 
				{0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}
			};
			
		System.out.println( maxAreaOfIsland1(grid) );	
			
	}
	
	
    public static int maxAreaOfIsland1(int[][] grid) {
    	int n=grid.length, m=grid[0].length;
        int[][] vis = new int[n][m];
        int maxArea = 0; 
        for(int i=0; i<n; i++) {
        	for(int j=0; j<m; j++) {
        		
        		if( (grid[i][j] == 1) && (vis[i][j] != 1) ) {
        			Cell c = new Cell(i, j);
        			int coveredArea = traverseAndGetCoveredArea(c, grid, vis);
        			maxArea = Math.max(maxArea, coveredArea);
        		}
        		
        	}
        }
        
        return maxArea;
    }
    
    
    public static int traverseAndGetCoveredArea(Cell cell , int[][] grid, int[][] vis) {
    	int area = 0;
    	Queue<Cell> que = new LinkedList<>();
    	vis[cell.r][cell.c] = 1; 
    	que.add(cell); 
    	//expand the area in top-down and left-right , till u find 1's 
    	while(!que.isEmpty()) {
    		Cell pollCell = que.poll();
    		area += 1; 
    		int r=pollCell.r, c=pollCell.c;
    		//top check 
    		if( ( r != 0) && (grid[r-1][c] == 1) && (vis[r-1][c] != 1) ) {
    			vis[r-1][c] = 1;
    			que.add(new Cell(r-1, c));
    		}
    		
    		//down check 
    		if( ( r != grid.length-1) && (grid[r+1][c] == 1) && (vis[r+1][c] != 1) ) {
    			vis[r+1][c] = 1;
    			que.add(new Cell(r+1, c));
    		}
    		
    		//left check 
    		if( ( c != 0) && (grid[r][c-1] == 1) && (vis[r][c-1] != 1) ) {
    			vis[r][c-1] = 1;
    			que.add(new Cell(r, c-1));
    		}
    		
    		
    		//right check
    		if( ( c != grid[0].length-1) && (grid[r][c+1] == 1) && (vis[r][c+1] != 1) ) {
    			vis[r][c+1] = 1;
    			que.add(new Cell(r, c+1));
    		}
    		
    	}
    	return area;
    }
	
    
    static class Cell{
    	int r; 
    	int c;
    	Cell(int i, int j){
    		this.r = i; 
    		this.c = j;
    	}
    }
    
    
}
