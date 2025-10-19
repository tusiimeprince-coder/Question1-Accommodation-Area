package com.speke.apartments;

import java.util.Scanner;

/**
 * Base class representing a general accommodation area
 * Contains common properties and methods for all areas
 */
abstract class AccommodationArea {
    private String areaName;
    private int occupants;
    private boolean[] lights;
    
    protected static final int MAX_LIGHTS = 3;
    
    public AccommodationArea(String name) {
        this.areaName = name;
        this.occupants = 0;
        this.lights = new boolean[MAX_LIGHTS];
    }
    
    public void addOccupants(int n) {
        if (n > 0) {
            occupants += n;
            System.out.println(n + " occupant(s) added to " + areaName);
        }
    }
    
    public void removeOccupants(int n) {
        if (n > 0) {
            occupants = Math.max(0, occupants - n);
            System.out.println(n + " occupant(s) removed from " + areaName);
        }
    }
    
    public boolean switchLightOn(int lightNumber) {
        if (isValidLightNumber(lightNumber)) {
            lights[lightNumber - 1] = true;
            System.out.println("Light " + lightNumber + " switched ON in " + areaName);
            return true;
        }
        return false;
    }
    
    public boolean switchLightOff(int lightNumber) {
        if (isValidLightNumber(lightNumber)) {
            lights[lightNumber - 1] = false;
            System.out.println("Light " + lightNumber + " switched OFF in " + areaName);
            return true;
        }
        return false;
    }
    
    public void reportStatus() {
        System.out.println("\n=== " + areaName + " Status Report ===");
        System.out.println("Occupants: " + occupants);
        System.out.print("Light States: ");
        for (int i = 0; i < MAX_LIGHTS; i++) {
            System.out.print("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
            if (i < MAX_LIGHTS - 1) System.out.print(" | ");
        }
        System.out.println("\n=================================");
    }
    
    private boolean isValidLightNumber(int lightNumber) {
        return lightNumber >= 1 && lightNumber <= MAX_LIGHTS;
    }
    
    public String getAreaName() {
        return areaName;
    }
    
    public int getOccupants() {
        return occupants;
    }
}

/**
 * Gym Area class
 */
class GymArea extends AccommodationArea {
    static final String AREA_CODE = "G";
    
    public GymArea() {
        super("Gym Area");
    }
}

/**
 * Swimming Area class
 */
class SwimmingArea extends AccommodationArea {
    static final String AREA_CODE = "P";
    
    public SwimmingArea() {
        super("Swimming Area");
    }
}

/**
 * Main controller class for Speke Apartments
 */
public class SpekeApartmentsManager {
    private Scanner scanner;
    private GymArea gymArea;
    private SwimmingArea swimmingArea;
    private AccommodationArea activeArea;
    
    public SpekeApartmentsManager() {
        scanner = new Scanner(System.in);
        gymArea = new GymArea();
        swimmingArea = new SwimmingArea();
        activeArea = gymArea;
    }
    
    public static void main(String[] args) {
        SpekeApartmentsManager manager = new SpekeApartmentsManager();
        manager.run();
    }
    
    public void run() {
        System.out.println("============================================");
        System.out.println("  SPEKE APARTMENTS ACCOMMODATION MANAGER");
        System.out.println("============================================");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            String choice = getValidatedInput("Enter your choice: ").toUpperCase();
            
            switch (choice) {
                case "S":
                    selectActiveArea();
                    break;
                case "W":
                    addOccupants();
                    break;
                case "X":
                    removeOccupants();
                    break;
                case "Y":
                    switchLightOn();
                    break;
                case "Z":
                    switchLightOff();
                    break;
                case "R":
                    reportStatus();
                    break;
                case "Q":
                    running = false;
                    System.out.println("Thank you for using Speke Apartments Manager. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter S, W, X, Y, Z, R, or Q.");
            }
        }
        
        scanner.close();
    }
    
    private void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("Active Area: " + activeArea.getAreaName());
        System.out.println("S - Select active area (G = Gym, P = Swimming)");
        System.out.println("W - Add occupants to active area");
        System.out.println("X - Remove occupants from active area");
        System.out.println("Y - Switch ON a light (1-3)");
        System.out.println("Z - Switch OFF a light (1-3)");
        System.out.println("R - Report status");
        System.out.println("Q - Quit program");
        System.out.println("===============================");
    }
    
    private void selectActiveArea() {
        System.out.println("\n--- Select Active Area ---");
        System.out.println("G - Gym Area");
        System.out.println("P - Swimming Area");
        
        String areaChoice;
        while (true) {
            areaChoice = getValidatedInput("Choose area (G/P): ").toUpperCase();
            if (areaChoice.equals("G")) {
                activeArea = gymArea;
                System.out.println("Gym Area is now active");
                break;
            } else if (areaChoice.equals("P")) {
                activeArea = swimmingArea;
                System.out.println("Swimming Area is now active");
                break;
            } else {
                System.out.println("Invalid area! Please enter G for Gym or P for Swimming.");
            }
        }
    }
    
    private void addOccupants() {
        System.out.println("\n--- Add Occupants ---");
        int n = getValidatedIntegerInput("Enter number of occupants to add: ");
        
        if (n > 0) {
            activeArea.addOccupants(n);
        } else {
            System.out.println("Error: Number must be positive!");
        }
    }
    
    private void removeOccupants() {
        System.out.println("\n--- Remove Occupants ---");
        int n = getValidatedIntegerInput("Enter number of occupants to remove: ");
        
        if (n > 0) {
            activeArea.removeOccupants(n);
        } else {
            System.out.println("Error: Number must be positive!");
        }
    }
    
    private void switchLightOn() {
        System.out.println("\n--- Switch Light ON ---");
        int lightNumber = getValidatedLightInput();
        
        if (lightNumber != -1) {
            activeArea.switchLightOn(lightNumber);
        }
    }
    
    private void switchLightOff() {
        System.out.println("\n--- Switch Light OFF ---");
        int lightNumber = getValidatedLightInput();
        
        if (lightNumber != -1) {
            activeArea.switchLightOff(lightNumber);
        }
    }
    
    private void reportStatus() {
        activeArea.reportStatus();
    }
    
    private int getValidatedIntegerInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer number!");
            }
        }
    }
    
    private int getValidatedLightInput() {
        int lightNumber = getValidatedIntegerInput("Enter light number (1-3): ");
        
        if (lightNumber >= 1 && lightNumber <= 3) {
            return lightNumber;
        } else {
            System.out.println("Error: Light number must be 1, 2, or 3!");
            return -1;
        }
    }
    
    private String getValidatedInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}