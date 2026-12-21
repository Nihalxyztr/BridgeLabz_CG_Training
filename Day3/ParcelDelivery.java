package Day3;

import java.util.Scanner;

/**
 * ParcelDelivery
 * 15. Parcel Delivery Priority Lane Score Assigner
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: 
fragile adds +40 points, perishable adds +50 points, 
express adds +30 points, and distance over 200 km adds +20 points. 
Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input


Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output



Priority Score: 90 | Tier: Tier-1 Urgent
 */
public class ParcelDelivery {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Is the parcel Fragile?");
    String Fragile=sc.next();
    System.out.println("Is the parcel Perishable?");
    String Perishable= sc.next();
    System.out.println("Express Delivery?");
    String Express= sc.next();
    System.out.println("Distance");
    int Distance=sc.nextInt();
    int points=0;
    if(Fragile.equalsIgnoreCase("Yes")){
        points+=40;
    }
    if(Perishable.equalsIgnoreCase("Yes")){
        points+=50;
    }
    if(Express.equalsIgnoreCase("Yes")){
        points+=30;
    }
    if(Distance>200){
        points+=20;
    }
    String tier="";
    if(points>=80){
        tier="Tier-1 Urgent";
    }
    else if(points>=40 && points <80){
        tier="Tier-2 Fast";
    }
    else{
        tier="Tier-3 Standard";
    }
    System.out.println("Priority Score: "+points+"Tier : "+tier);
    sc.close();

}
    
}