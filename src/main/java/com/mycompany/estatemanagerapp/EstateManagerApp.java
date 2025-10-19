package com.mycompany.estatemanagerapp;

import java.util.Scanner;

/**
 *
 * @author ezra
 */

public class EstateManagerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Area activeArea = gym;

        System.out.println("=== Welcome to Speke Apartments Estate Manager ===");

        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON light");
            System.out.println("Z – Switch OFF light");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String areaChoice = sc.nextLine().trim().toUpperCase();
                    if (areaChoice.equals("G")) {
                        activeArea = gym;
                        System.out.println("Active area set to Gym Area.");
                    } else if (areaChoice.equals("P")) {
                        activeArea = pool;
                        System.out.println("Active area set to Swimming Area.");
                    } else {
                        System.out.println("Invalid choice! Please enter G or P.");
                    }
                    break;

                case "W":
                    int add = getValidatedInteger(sc, "Enter number of occupants to ADD: ");
                    activeArea.addOccupants(add);
                    System.out.println(add + " occupants added to " + activeArea.getName());
                    break;

                case "X":
                    int remove = getValidatedInteger(sc, "Enter number of occupants to REMOVE: ");
                    activeArea.removeOccupants(remove);
                    System.out.println(remove + " occupants removed from " + activeArea.getName());
                    break;

                case "Y":
                    int onLight = getValidatedLightNumber(sc, "Enter light number (1–3) to SWITCH ON: ");
                    activeArea.switchOnLight(onLight);
                    System.out.println("Light " + onLight + " switched ON in " + activeArea.getName());
                    break;

                case "Z":
                    int offLight = getValidatedLightNumber(sc, "Enter light number (1–3) to SWITCH OFF: ");
                    activeArea.switchOffLight(offLight);
                    System.out.println("Light " + offLight + " switched OFF in " + activeArea.getName());
                    break;

                case "R":
                    activeArea.reportStatus();
                    break;

                case "Q":
                    running = false;
                    System.out.println("Exiting system... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid menu choice! Try again.");
            }
        }
        sc.close();
    }
    
        // === Helper methods ===
    private static int getValidatedInteger(Scanner sc, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                num = Integer.parseInt(input);
                if (num >= 0) break;
                else System.out.println("Enter a non-negative integer!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter an integer.");
            }
        }
        return num;
    }

    private static int getValidatedLightNumber(Scanner sc, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                num = Integer.parseInt(input);
                if (num >= 1 && num <= 3) break;
                else System.out.println("Light number must be 1, 2, or 3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter 1, 2, or 3.");
            }
        }
        return num;
    }
}
