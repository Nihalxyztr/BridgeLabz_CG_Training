package Day3;

import java.util.Scanner;

/**
 * AccessRightCheker
 * Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number:
 1 = View, 2 = Edit, and 4 = Delete. 
 For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag 
checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input


Permission Code: 5
Sample Output


Code 5 -> View: Yes | Edit: No | Delete: Yes
 */
public class AccessRightCheker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int input = sc.nextInt();
        int view = 1;
        int Edit=2;
        int Delete=4;

        String viewResult=(input&view)!=0?"Yes":"No";
        String EditResult=(input&Edit)!=0?"Yes":"No";
        String DeleteResult=(input&Delete)!=0?"Yes":"No";

        System.out.println("Code "+input +" -> View : "+viewResult+" | Edit : "+EditResult+" | Delete : "+DeleteResult);
    }
}
