/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fuelcostestimator;

import java.util.Scanner;

/**
 *
 * @author hazel
 */
/*
Activity 3 – Fuel Cost Estimator
A driver wants to estimate the fuel cost of a trip. Write a Java program that calculates:
• Fuel needed
• Total cost of the trip
Program Requirements
Use methods with parameters and return values.
Create the following methods:
• calculateFuelNeeded(double distance, double consumption)
• calculateTripCost(double litresNeeded, double fuelPrice)
Both methods must return values.
Steps
1. Ask the user to enter:
o Distance of trip (km)
o Fuel consumption (km per litre)
o Fuel price per litre
2. Calculate fuel required.
3. Calculate trip cost.
4. Display the results.
Formula
fuelNeeded = distance / consumption
tripCost = fuelNeeded * fuelPrice
Example Output
Enter distance: 200
Enter fuel consumption (km per litre): 10
Enter fuel price per litre: 24
Fuel needed: 20 litres
Trip cost: R480
*/
public class FuelCostEstimator {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Please enter the distance of the trip in km: ");
        double distance = scan.nextDouble();
        scan.nextLine();
         System.out.print("Please enter the Fuel consumption (km per litre): ");
        double fuelRate = scan.nextDouble();
        scan.nextLine(); System.out.print("Please enter the Fuel price per litre: ");
        double price = scan.nextDouble();
        scan.nextLine();
        
        double fuelNeed = calculateFuelNeeded(distance, fuelRate);
        double tripCost = calculateTripCost(fuelNeed ,price);
        
        System.out.println("Fuel needed: "+ fuelNeed);
        System.out.println("Trip Cost: R "+ tripCost);

        scan.close();
    }
    
    public static double calculateFuelNeeded(double distance, double consumption)
    {
        double fuelNeed  = distance / consumption;

        return fuelNeed;
    }
    
     public static double calculateTripCost(double litresNeeded, double fuelPrice)
    {
        double tripCost = litresNeeded * fuelPrice;
        
        return tripCost;
    }
}
