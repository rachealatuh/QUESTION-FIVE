import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * EstatesManager - Main application class for controlling Accommodation Areas
 * at Speke Apartments in Kampala
 * 
 * Provides a menu-driven interface for managing Gym and Swimming areas
 */
public class EstatesManager {
    private static GymArea gymArea;
    private static SwimmingArea swimmingArea;
    private static AccommodationArea activeArea;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        // Initialize areas and scanner
        gymArea = new GymArea();
        swimmingArea = new SwimmingArea();
        activeArea = gymArea; // Default to gym area
        scanner = new Scanner(System.in);
        
        System.out.println("=== SPEKE APARTMENTS ESTATES MANAGER ===");
        System.out.println("Welcome to the Accommodation Area Control System");
        System.out.println("Default active area: " + activeArea.getAreaName());
        System.out.println();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().toUpperCase().trim();
            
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
                    turnOnLight();
                    break;
                case "Z":
                    turnOffLight();
                    break;
                case "R":
                    reportStatus();
                    break;
                case "Q":
                    running = false;
                    System.out.println("Thank you for using Speke Apartments Estates Manager!");
                    System.out.println("System shutting down...");
                    break;
                default:
                    System.out.println("Invalid option! Please select from the menu options.");
                    break;
            }
            
            if (running) {
                System.out.println();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Display the main menu
     */
    private static void displayMenu() {
        System.out.println("=== MAIN MENU ===");
        System.out.println("Active Area: " + activeArea.getAreaName());
        System.out.println();
        System.out.println("S - Select active area (G = Gym, P = Swimming)");
        System.out.println("W - Add occupants to active area");
        System.out.println("X - Remove occupants from active area");
        System.out.println("Y - Turn ON light (1-3)");
        System.out.println("Z - Turn OFF light (1-3)");
        System.out.println("R - Report status");
        System.out.println("Q - Quit program");
        System.out.print("\nEnter your choice: ");
    }
    
    /**
     * Handle area selection
     */
    private static void selectActiveArea() {
        System.out.print("Select area (G for Gym, P for Swimming): ");
        String areaChoice = scanner.nextLine().toUpperCase().trim();
        
        switch (areaChoice) {
            case "G":
                activeArea = gymArea;
                System.out.println("Active area changed to: " + activeArea.getAreaName());
                break;
            case "P":
                activeArea = swimmingArea;
                System.out.println("Active area changed to: " + activeArea.getAreaName());
                break;
            default:
                System.out.println("Invalid selection! Please enter G for Gym or P for Swimming.");
                selectActiveArea(); // Recursive call for re-prompting
                break;
        }
    }
    
    /**
     * Add occupants with input validation
     */
    private static void addOccupants() {
        int count = getValidInteger("Enter number of occupants to add: ");
        
        if (count <= 0) {
            System.out.println("Invalid input! Number of occupants must be positive.");
            return;
        }
        
        int initialCount = activeArea.getOccupantCount();
        activeArea.addOccupants(count);
        int finalCount = activeArea.getOccupantCount();
        
        if (finalCount > initialCount) {
            System.out.println("Successfully added " + (finalCount - initialCount) + 
                             " occupants to " + activeArea.getAreaName());
            System.out.println("Current occupants: " + finalCount);
        } else {
            System.out.println("Could not add occupants. Area may be at capacity or in maintenance mode.");
        }
    }
    
    /**
     * Remove occupants with input validation
     */
    private static void removeOccupants() {
        int count = getValidInteger("Enter number of occupants to remove: ");
        
        if (count <= 0) {
            System.out.println("Invalid input! Number of occupants must be positive.");
            return;
        }
        
        if (activeArea.removeOccupants(count)) {
            System.out.println("Successfully removed " + count + 
                             " occupants from " + activeArea.getAreaName());
            System.out.println("Current occupants: " + activeArea.getOccupantCount());
        } else {
            System.out.println("Cannot remove " + count + " occupants. " +
                             "Current occupant count: " + activeArea.getOccupantCount());
        }
    }
    
    /**
     * Turn on a specific light with validation
     */
    private static void turnOnLight() {
        int lightNumber = getValidLightNumber("Enter light number to turn ON (1-3): ");
        
        if (activeArea.turnOnLight(lightNumber)) {
            System.out.println("Light " + lightNumber + " turned ON in " + activeArea.getAreaName());
        } else {
            System.out.println("Failed to turn on light. Invalid light number.");
        }
    }
    
    /**
     * Turn off a specific light with validation
     */
    private static void turnOffLight() {
        int lightNumber = getValidLightNumber("Enter light number to turn OFF (1-3): ");
        
        if (activeArea.turnOffLight(lightNumber)) {
            System.out.println("Light " + lightNumber + " turned OFF in " + activeArea.getAreaName());
        } else {
            System.out.println("Failed to turn off light. Invalid light number.");
        }
    }
    
    /**
     * Display status report for active area
     */
    private static void reportStatus() {
        System.out.println("=== STATUS REPORT ===");
        System.out.println(activeArea.getStatusReport());
    }
    
    /**
     * Get valid integer input with error handling
     * @param prompt Prompt message for user
     * @return Valid integer input
     */
    private static int getValidInteger(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    /**
     * Get valid light number (1-3) with error handling
     * @param prompt Prompt message for user
     * @return Valid light number (1-3)
     */
    private static int getValidLightNumber(String prompt) {
        while (true) {
            int lightNumber = getValidInteger(prompt);
            if (lightNumber >= 1 && lightNumber <= 3) {
                return lightNumber;
            } else {
                System.out.println("Invalid light number! Please enter 1, 2, or 3.");
            }
        }
    }
}