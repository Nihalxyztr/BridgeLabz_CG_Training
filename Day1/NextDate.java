import java.util.Scanner;

public class NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the date ");
        int day=sc.nextInt();
        int month=sc.nextInt();
        int year=sc.nextInt();

       if(month==2){
        if(isLeap(year)){
            if(day<29){
                day++;
            }else{
                day =1;
                month++;
            }
        }else{
            if(day<28){
                day++;

            }else{
                day=1;
                month++;
            }
        }
       }else if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
        if(day<31){
            day++;
        }
        else if(day==31 && month==12){
            day=1;
            month=1;
            year++;
        }
        else{
            day=1;
            month++;
        }
       }
       else{
        if(day<30){
            day++;
        }else{
            day=1;
            month++;
        }
       }
       System.out.printf("Next Date: %02d-%02d-%d", day, month, year);
       sc.close();

    }
static boolean isLeap(int year) {
    return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
}
}
