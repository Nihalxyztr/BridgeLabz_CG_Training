import java.util.Scanner;
public class CargoShip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the zone N/S/E/W");
        char zone=sc.next().charAt(0);
        System.out.println("Enter the weight");
        int weight= sc.nextInt();
        System.out.println("is the parcel hazardous? yes/no");
        String haz=sc.next();
        System.out.println("Priority ? yes/no");
        String pri=sc.next();
        int charge=0;
        if(zone=='N'){
            charge=12;
        }
        else if(zone=='S'){
            charge=15;
        }
        else if(zone=='E'){
            charge=18;
        }
        else{
            charge=14;
        }

        int base=weight*charge;
        double total=base;
        double heavyfee=0;
        if(weight>50){
            heavyfee=0.1 *base;
            total+=heavyfee;
        }
        int hazfee=0;
        if(haz.equalsIgnoreCase("yes")){
            hazfee=500;
            total+=hazfee;
        }
        if(pri.equalsIgnoreCase("yes")){
            total*=1.25;
        }
        System.out.println("Base fee "+base);
        System.err.println("heavy fee "+ heavyfee);
        System.out.println("Hazardous fee "+ hazfee);
        System.out.println("priority total "+ total);
        sc.close();
    }
}
