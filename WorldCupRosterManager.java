package co.codetest.foundation.homework;

import java.util.Scanner;

public class WorldCupRosterManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] players = null;

        // Input until at least 5 names
        while (true) {
            System.out.println("Enter football player names in the World Cup format:");
            System.out.println("Name1;Name2;Name3;Name4;Name5");

            System.out.print("\n[+] Enter at least 5 Names: ");
            String input = sc.nextLine();

            players = input.split(";");

            if (players.length >= 5) {
                break;
            } else {
                System.out.println("You must enter at least 5 names!\n");
            }
        }

        int choice;

        do {
            System.out.println("\n=== WORLD CUP ROSTER MANAGER ===");
            System.out.println("1. Clean and Display Roster (Uppercase & Trimmed)");
            System.out.println("2. Search Player by Name");
            System.out.println("3. Generate Player Initials/Short Names");
            System.out.println("4. Exit");

            System.out.print("[+] Choose an option: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.println("\n=== Cleaned Player List ===");

                    for (String player : players) {
                        System.out.println(player.trim().toUpperCase());
                    }
                    break;

                case 2:
                    System.out.print("\nEnter player name to search: ");
                    String search = sc.nextLine().trim();

                    boolean found = false;

                    for (String player : players) {

                        if (player.trim().equalsIgnoreCase(search)) {
                            System.out.println("Player Found: " + player.trim());
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Player NOT Found.");
                    }

                    break;

                case 3:

                    System.out.println("\n=== Player Short Names ===");

                    for (String player : players) {

                        player = player.trim();

                        String[] words = player.split("\\s+");

                        if (words.length == 1) {
                            // Single name
                            System.out.println(player);
                        } else {

                            String shortName = words[0].charAt(0) + ". ";

                            // Append the remaining words
                            for (int i = 1; i < words.length; i++) {
                                shortName += words[i];

                                if (i < words.length - 1) {
                                    shortName += " ";
                                }
                            }

                            System.out.println(" -> " + shortName);
                        }
                    }

                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 4);
    }
}