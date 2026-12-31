package Day4;

import java.util.Scanner;

/**
 * SaddlePointLookOut
 * 3. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) 
for a special saddle lookout—a point that is strictly the lowest elevation
 in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1)
   public static void main(String[] args) {
        int[][] g = { {3,7,8}, {9,11,13}, {15,16,17} };
        for (int r = 0; r < 3; r++) {
            int minC = 0;
             for (int c = 1; c < 3; c++) if (g[r][c] < g[r][minC]) minC = c;
            int val = g[r][minC]; boolean colMax = true;
            for (int rr = 0; rr < 3; rr++) if (g[rr][minC] > val) { colMax = false; break; }
            if (colMax) { System.out.printf("Saddle Point: %d at (Row %d, Col %d)%n", val, r + 1, minC + 1); return; }
        }
        System.out.println("No Saddle Point");
    }
 */
public class SaddlePointLookOut {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size");
        int n = sc.nextInt();
        int grid[][]=new int[n][n];
        System.out.println("Enter the Elemnnts");
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        boolean found =false;
        for(int i=0;i<n;i++){
            int mincol=0;
            for(int j=1;j<n;j++){
                if(grid[i][j]<grid[i][mincol]){
                    mincol=j;
                }
            }
            boolean isMax=true;
            for(int k=0;k<n;k++){
                if(grid[k][mincol]>grid[i][mincol]){
                    isMax=false;
                    break;
                }
            }
            
            if(isMax){
                 System.out.println(
                    "Saddle Point: " + grid[i][mincol] +
                    " at (Row " + (i + 1) +
                    ", Col " + (mincol + 1) + ")"
                );
                found =true;
            }
        }
        if(!found){
            System.out.println("No Saddle Point Found");
        }

        sc.close();
    }
}