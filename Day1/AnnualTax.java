
import java.util.Scanner;

public class AnnualTax {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter annual income: ");
        double income=sc.nextDouble();
        double tax=0;
        if(income<=300000){
            tax = 0;
        }
        else if(income<=700000){
            tax=(income - 300000)*5/100;
        }
        else if(income<=1200000){
            tax=(400000*5/100)+(income-700000)*10/100;
        }
        else{
            tax=(400000*5/100)+(500000*10/100)+(income-1200000)*15/100;
        }
        double cess=tax*4/100;
        double totalTax=tax+cess;
        double takeHome=income-totalTax;
        System.out.println("Base Tax " + tax);
        System.out.println("Cess " + cess);
        System.out.println("Total Tax " + totalTax);
        System.out.println("Net Take-Home " + takeHome);
        sc.close();
    }
}
