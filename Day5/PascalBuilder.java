package Day5;

/**
 * PascalBuilder
 * 4. Number Triangle Pascal Rows Builder (5 Rows)
Scenario
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: 
Row 1 is [1], Row 2 is [1, 1],
 Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
Construct all 5 rows neatly and display each row.
Outer Edges: Every row starts and ends with 1.
Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
Problem Requirement
Generate and print the first 5 rows of Pascal's number triangle.
Sample Input
Rows: 5
Sample Output
1 
1 1 
1 2 1 
1 3 3 1
1 4 6 4 1
 */
public class PascalBuilder {
    public static void main(String[] args) {
        int n = 5;
        for(int row=0;row<n;row++){
            int val=1;
            for(int col=0;col<=row;col++){
                System.out.print(val+" ");
                val=val*(row-col)/(col+1);
            }
            System.out.println();
        }

    }
    
}