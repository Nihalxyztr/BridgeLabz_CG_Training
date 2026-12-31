package Day4;

import java.util.Scanner;

/**
 * GridRotation
 * 2. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid 
([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right 
to achieve the crisp 90-degree clockwise rotation in place.
1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]

public class A17_L2_RotateGrid90 {   
  public static void main(String[] args) {     
      int[][] g = { {1,2,3}, {4,5,6}, {7,8,9} };    
      for (int r = 0; r < 3; r++) for (int c = r + 1; c < 3; c++) 
      { int t = g[r][c]; g[r][c] = g[c][r]; g[c][r] = t; }
       for (int r = 0; r < 3; r++) { int t = g[r][0]; g[r][0] = g[r][2]; g[r][2] = t; }
        System.out.println("Rotated 90 Clockwise:"); 
    for (int r = 0; r < 3; r++) System.out.printf("[%d, %d, %d]%n", g[r][0], g[r][1], g[r][2]); } }
 */
public class GridRotation {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n*n grid size");
    int n = sc.nextInt();
    System.out.println("Enter the elemnents");
    int[][] grid= new int[n][n];
    for(int i =0;i<n;i++){
        for(int j=0;j<n;j++){
            grid[i][j]=sc.nextInt();
        }
    }
    for(int i =0;i<n;i++){
        for(int j=i+1;j<n;j++){
            int temp =grid[i][j];
            grid[i][j]=grid[j][i];
            grid[j][i]=temp;
        }
    }
    for(int i=0;i<n;i++){
        int left =0;
        int right = n-1;
        while(left<right){
            int temp=grid[i][left];
            grid[i][left]=grid[i][right];
            grid[i][right]=temp;
            left++;
            right--;
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.print(grid[i][j]+" ");
        }
    }
    sc.close();
}
    
}