/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//Reference List
// 1. loch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
// 2. Farrell, J. (2023). Java Programming (10th ed.). Cengage Learning.
// 3. DeepSeek. (2024). DeepSeek Chat (Sep 4 version) 
//4. The Independent Institute of Education (The IIE). (2024). Varsity College

import java.util.Scanner;

public class SeriesApp {              // IIE VARSITY COLLEGE
    public static void main(String[] args) {
        Series manager = new Series();
        Scanner mainScanner = new Scanner(System.in);
        String menuLaunchInput;

        // THE PROMT REQUIRED BY USER
        System.out.println("LATEST SERIES - 2025");      // IIE VARSITY COLLEGE
        System.out.println("*****************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        menuLaunchInput = mainScanner.nextLine().trim();

        if (!menuLaunchInput.equals("1")) {      // IIE VARSITY COLLEGE
            System.out.println("Exiting application. Goodbye.");
            mainScanner.close();
            return;
        }

        int choice;
        do {
            printMenu();
            System.out.print("Please select one of the following menu items: ");
            String rawInput = mainScanner.nextLine();

            try {
                choice = Integer.parseInt(rawInput);
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    manager.CaptureSeries();
                    break;
                case 2:
                    manager.SearchSeriesInteractive();
                    break;
                case 3:
                    manager.UpdateSeriesInteractive();
                    break;
                case 4:
                    manager.DeleteSeriesInteractive();
                    break;
                case 5:
                    manager.SeriesReport();
                    break;
                case 6:
                    manager.ExitSeriesApplication();
                    mainScanner.close();
                    return;
                default:
                    System.out.println("Unknown option. Try again.");
            }

            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            menuLaunchInput = mainScanner.nextLine().trim();
            if (!menuLaunchInput.equals("1")) {
                choice = 6;
            }

        } while (choice != 6);

        System.out.println("Exiting application. Goodbye.");
        mainScanner.close();
    }

    private static void printMenu() {               // IIE VARSITY COLLEGE
        System.out.println("\n*****************************************************");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
    }
}

