/**
 * 1091. Shortest Path in Binary Matrix

Given an n x n binary matrix grid, return the length of the shortest clear path in the matrix. If there is no clear path, return -1.

A clear path in a binary matrix is a path from the top-left cell (i.e., (0, 0)) to the bottom-right cell (i.e., (n - 1, n - 1)) such that:

All the visited cells of the path are 0.
All the adjacent cells of the path are 8-directionally connected (i.e., they are different and they share an edge or a corner).
The length of a clear path is the number of visited cells of this path.

 

Example 1:
Input:
int[][] grid = new int[][]{{0, 1}, {1, 0}};
Output: 2

Example 2:
Input:
int[][] grid = new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};
Output: 4

Example 3:
Input:
int[][] grid = new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}};
Output: -1
 

Constraints:
n == grid.length
n == grid[i].length
1 <= n <= 100
grid[i][j] is 0 or 1
 */



package com.example.demo.leet_code;

import java.util.LinkedList;
import java.util.Queue;

public class LC1091_ShortestPathBinaryMatrix {

	public static void main(String[] args) {
		//int[][] grid = new int[][]{{0, 1}, {1, 0}};  //2
		//int[][] grid = new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};		//4
		int[][] grid = new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}};  //-1
		
		System.out.println( shortestPathBinaryMatrix1(grid) );
		
	}
	
	
    public static int shortestPathBinaryMatrix1(int[][] grid) {
    	int n=grid.length, m=grid[0].length;
    	int[][] vis = new int[n][m];
    	Queue<Cell> que = new LinkedList<>(); 
    	int distance = 1; 
    	if(grid[0][0] == 0) {
    		vis[0][0] = 1;
    		que.add(new Cell(0, 0)); 
    	}
    	
    	//traverse using que size each time 
    	while(!que.isEmpty()) {
    		int curQueSize = que.size(); 
    		for(int i=0; i<curQueSize; i++) {
    			//poll each element from que till cursize complete and just explore its neighbor 
    			Cell pollCell = que.poll();
    			int r=pollCell.r; 
    			int c=pollCell.c;
    			if(r==n-1 && c==m-1) return distance;
    			//move 8 direction 
    			//1.top
    			if( r!=0 && grid[r-1][c]==0 && vis[r-1][c]==0 ) {
    				vis[r-1][c] = 1; 
    				que.add(new Cell(r-1, c));
    			}
    			
    			//2.down 
    			if( r!=n-1 && grid[r+1][c]==0 && vis[r+1][c]==0 ) {
    				vis[r+1][c] = 1; 
    				que.add(new Cell(r+1, c));
    				//can reach n-1,n-1 position 
    				if( r+1==n-1 && c==m-1 ) return distance+1;  //distace is till parent, neighbor is d+1
    			}
    			
    			//3.left
    			if( c!=0 && grid[r][c-1]==0 && vis[r][c-1]==0 ) {
    				vis[r][c-1] = 1; 
    				que.add(new Cell(r, c-1));
    			}
    			
    			//4.right
    			if( c!=m-1 && grid[r][c+1]==0 && vis[r][c+1]==0 ) {
    				vis[r][c+1] = 1; 
    				que.add(new Cell(r, c+1));
    				//can reach n-1,n-1 position 
    				if( r==n-1 && c+1==m-1 ) return distance+1;  //distace is till parent, neighbor is d+1
    			}
    			
    			
    			//5. diagonal -> top-left
    			if( r!=0 && c!=0 && grid[r-1][c-1]==0 && vis[r-1][c-1]==0 ) {
    				vis[r-1][c-1] = 1; 
    				que.add(new Cell(r-1, c-1));
    			}
    			
    			//6. down-right 
    			if( r!=n-1 && c!=m-1 && grid[r+1][c+1]==0 && vis[r+1][c+1]==0 ) {
    				vis[r+1][c+1] = 1; 
    				que.add(new Cell(r+1, c+1));
    				//can reach n-1,n-1 position 
    				if( r+1==n-1 && c+1==m-1 ) return distance+1;  //distace is till parent, neighbor is d+1
    			}
    			
    			//7.top-right 
    			if( r!=0 && c!=m-1 && grid[r-1][c+1]==0 && vis[r-1][c+1]==0 ) {
    				vis[r-1][c+1] = 1; 
    				que.add(new Cell(r-1, c+1));
    			}
    			
    			//8.down-left
    			if( r!=n-1 && c!=0 && grid[r+1][c-1]==0 && vis[r+1][c-1]==0 ) {
    				vis[r+1][c-1] = 1; 
    				que.add(new Cell(r+1, c-1));
    			}
    			
    		}
    		distance += 1; 
    	}
    	
    	return -1;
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
