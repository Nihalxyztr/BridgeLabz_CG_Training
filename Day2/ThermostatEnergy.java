import java.util.Scanner;

/**
 * ThermostatEnergy
 * 9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season 
('S' Summer, 'W' Winter) and current room temperature in Celsius.
 In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'.
  In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input


Season: 'S' (Summer) | Room Temp: 26 C
Sample Output



Season: Summer | Temp: 26 C -> Mode: Eco Cool
 */
public class ThermostatEnergy {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Summer or winter S/W");
    char weather= sc.next().charAt(0);
    System.out.println("Enter the Temprature in celcius");
    int temperature= sc.nextInt();
    String mode = "";
    if(weather=='S'){
        if(temperature>28){
            mode = "High Cool";
        }
        else if(temperature>=23 && temperature<=28){
             mode = "Eco Cool";
        }
        else{
            mode = "Fan Only";
        }
    }else{
        if(temperature<16){
            mode = "High Heat";
        }
        else if(temperature>=16 && temperature<=22){
            mode = "Eco Heat";
        }
        else{
            mode = "Fan Only";
        }
    }
    String season = (weather == 'S') ? "Summer" : "Winter";
    System.out.println("Season: " + season + " | Temp: " + temperature + " C -> Mode: " + mode);
    sc.close();
}
    
}