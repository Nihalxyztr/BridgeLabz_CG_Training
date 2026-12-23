package Day5;

/**
 * LongestConsecutiveSequence
 * 8. Number Line Longest Consecutive Run Spotter
Scenario
Race coordinator Vikram receives mixed finish-badge numbers
 ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run
  (here 1, 2, 3, 4 gives length 4).
Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates)
 to print the longest run length.
1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
2. Output: Print longest consecutive whole-number sequence length.
Problem Requirement
Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
Sample Input


Badge Numbers: [100, 4, 200, 1, 3, 2]
Sample Output


Longest Consecutive Run Length: 4
 */
import java.util.*;
public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int [] arr= {100, 4, 200, 1, 3, 2};
        Arrays.sort(arr);
        int count=1;
        int max=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]==arr[i-1]+1){
                count++;
            }
            else{
                count=1;
            }
            max=Math.max(max,count);
        }
        System.out.println("Longest Consecutive Run Length: "+max);

    }

    
}