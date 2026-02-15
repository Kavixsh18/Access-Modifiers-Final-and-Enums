/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;
import java.util.*;

/**
 *
 * @author readi
 */
public class Main{
    public static void main(String[] args){

        Scanner a = new Scanner(System.in);

        //USER INPUITT
        System.out.println("Enter a car brand:");
        String brand = a.nextLine();

        System.out.println("Enter a car type (SEDAN, SUV, HATCHBACK, COUPE, CONVERTIBLE, TESLA, LIGHTNING_MCQUEEN):");

        CarType type = null;

        // ✅ Validate enum input to prevent crash
        while (type == null) {
            try {
                type = CarType.valueOf(a.nextLine().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid car type. Please enter a valid type:");
                System.out.println("SEDAN, SUV, HATCHBACK, COUPE, CONVERTIBLE, TESLA, LIGHTNING_MCQUEEN");
            }
        }

        // ✅ Create vehicle ONLY ONCE so speed does not reset
        Vehicle car = new Vehicle(brand, type);

        while (true) {

            System.out.println("Nitro Turbo boost? (yes/no):");
            String nitroInput = a.nextLine();

            car.displayDetails();

            if (nitroInput.equalsIgnoreCase("yes")) {
                car.nitroBoost();
            } else if (nitroInput.equalsIgnoreCase("no")) {
                System.out.println("Nitro Boost not activated.");
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                continue;
            }

            // ✅ Ask user if they want to continue
            System.out.println("Do you want to try again? (yes/no):");
            String again = a.nextLine();

            if (!again.equalsIgnoreCase("yes")) {
                System.out.println("Program ended.");
                break;
            }
        }

        a.close();
    }
}

//Enum for type car
enum CarType {
    SEDAN, SUV, HATCHBACK, COUPE, CONVERTIBLE, TESLA, LIGHTNING_MCQUEEN
}

//CAR CLASS 
class Car {

    //private variable
    private String brand;
    private int speed;

    //final constant 
    public static final int MAX_SPEED = 530;

    //constructor
    public Car(String brand) {
        this.brand = brand;
        this.speed = 0; // Initialize speed to 0
    }

    //public method to set speed
    public void displayDetails(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    //protected method accessibnl;e in child class
    protected void adjustSpeed(int newSpeed){
        if (newSpeed >= 0 && newSpeed <= MAX_SPEED){
            this.speed = newSpeed;
        } else {
            speed = MAX_SPEED; // Set to max speed if newSpeed exceeds limit
        }
    }

    public String getBrand(){
        return brand;
    }

    public int getSpeed(){
        return speed;
    }
}

//CHILD CLASS
class Vehicle extends Car {

    private CarType type;

    public Vehicle(String brand, CarType type){
        super(brand);
        this.type = type;
    }

    // ✅ Override displayDetails to include type
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Type: " + type);
    }

    public void nitroBoost(){

        if (getSpeed() >= MAX_SPEED) {
            System.out.println("Maximum speed reached! Cannot boost further.");
            return;
        }

        System.out.println("Nitro boost activated! Speed increased by 100 km/h.");

        int before = getSpeed();
        adjustSpeed(getSpeed() + 100); // Increase speed by 100 km/h

        System.out.println("Previous speed: " + before + " km/h");
        System.out.println("Current speed: " + getSpeed() + " km/h");
    }
}
