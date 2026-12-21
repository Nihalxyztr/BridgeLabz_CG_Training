package Day3;

import java.util.Scanner;

/**
 * 
 * UniversityEndingScore
11. University Ending Score & Honors Standing Converter
Scenario
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage
, converts percentage to a 10-point score (percentage / 10.0), 
and checks honors: >= 8.5 earns 'First Division with Distinction' 
(only if every single subject mark is >= 50), >= 6.0 earns 'First Division', 
>= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
Sample Input


Marks: 92, 88, 90
Sample Output


Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
 */
public class UniversityEndingScore {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enetr Three Marks ");
    int marks1=sc.nextInt();
    int marks2=sc.nextInt();
    int marks3=sc.nextInt();

    double percentage= ((marks1+marks2+marks3)/300.00)*100.00;
    percentage = Math.round(percentage * 100.0) / 100.0;
    percentage = Math.round(percentage * 100.0) / 100.0;
    double honors = percentage/10.00;
    honors = Math.round(honors * 100.0) / 100.0;
    boolean AboveOrEqual50 =false;
    if(marks1>=50 && marks2>=50 && marks3>=50){
        AboveOrEqual50=true;
    }
    boolean lessthan40=false;
    if(marks1<40 || marks2<40|| marks3<40){
        lessthan40=true;
    }
    String StandingResult="";
    if(honors>=8.5 && AboveOrEqual50){
        StandingResult="First Division with Distinction";
    }
    else if(honors>=6.0 && !lessthan40){
        StandingResult="First Division";
    }
    else if(honors>=4.0 && !lessthan40){
        StandingResult="Pass";
    }
    else{
        StandingResult="Fail";
    }
    System.out.println("Percentage: "+percentage+" | Score: "+honors+"/10.0 | Standing: "+StandingResult);
    sc.close();
}
    
}