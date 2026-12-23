package Day5;

/**
 * DailyProfit
 * 5. Daily Profit Best Unbroken Streak Total
Scenario
Shop owner Harish records daily net profit/loss across 8 bumpy days:
 [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
Extend or Restart: Choose max(current day alone, running streak + current day).
Peak Total: Save and print the maximum unbroken streak total.
Problem Requirement
Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
Sample Input
Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
Sample Output
Best Unbroken Streak Total: 6
We gonna Use Kadanes Algortihm
 */
public class DailyProfit {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};
        int currSum=arr[0],MaxSum=arr[0];
        for(int i=1;i<arr.length;i++){
            currSum=Math.max(arr[i],currSum+arr[i]);
            MaxSum=Math.max(currSum,MaxSum);
        }
        System.out.print("Best Unbroken Streak : "+MaxSum);
    }

    
}