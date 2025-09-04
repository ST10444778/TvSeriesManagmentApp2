/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//Reference List
// 1. loch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
// 2. Farrell, J. (2023). Java Programming (10th ed.). Cengage Learning.
// 3. DeepSeek. (2024). DeepSeek Chat (Sep 4 version) 
//4. The Independent Institute of Education (The IIE). (2024). Varsity College

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private final ArrayList<SeriesModel> seriesList;
    private final Scanner input;

    public Series() {
        seriesList = new ArrayList<>();
        input = new Scanner(System.in);
    }

    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***************");
        System.out.print("Enter the series id: ");
        String id = input.nextLine().trim();

        System.out.print("Enter the series name: ");
        String name = input.nextLine().trim();

        String age = readValidAge();

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = input.nextLine().trim();

        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
        System.out.println("Series processed successfully!!!");
    }

    private String readValidAge() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String raw = input.nextLine().trim();
            try {
                int a = Integer.parseInt(raw);
                if (a >= 2 && a <= 18) {
                    return String.valueOf(a);
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
            System.out.print("Please re-enter the series age >> ");
        }
    }

    public SeriesModel SearchSeries(String id) {   //OPEN AI WAS USED HERE
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    public void SearchSeriesInteractive() { // IIE VARSITY COLLEGE
        System.out.println("\n--- Search for a series ---");
        System.out.print("Enter the series id to search: ");
        String id = input.nextLine().trim();
        SeriesModel s = SearchSeries(id);
        if (s != null) {
            System.out.println("---");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("---");
        } else {
            System.out.println("---");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("---");
        }
    }

    public boolean UpdateSeries(String id, String newName, String newAge, String newEpisodes) { // IIE VARSITY COLLEGE
        SeriesModel s = SearchSeries(id);
        if (s == null) return false;
        if (newName != null && !newName.isBlank()) s.SeriesName = newName;
        if (newAge != null && !newAge.isBlank()) s.SeriesAge = newAge;
        if (newEpisodes != null && !newEpisodes.isBlank()) s.SeriesNumberOfEpisodes = newEpisodes;
        return true;
    }

    public void UpdateSeriesInteractive() {   // IIE VARSITY COLLEGE
        System.out.println("\n--- Update series age restriction ---");
        System.out.print("Enter the series id to update: ");
        String id = input.nextLine().trim();
        SeriesModel s = SearchSeries(id);
        if (s == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            return;
        }

        System.out.print("Enter the series name: ");
        String newName = input.nextLine();
        if (newName.isBlank()) newName = s.SeriesName; // Keep old name if blank

        String newAge;
        System.out.print("Enter the age restriction: ");
        newAge = input.nextLine();
        // If the new age is blank, keep the old one. If not, validate it.
        if (!newAge.isBlank()) {
            while (!isValidAgeString(newAge)) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                newAge = input.nextLine();
            }
        } else {
            newAge = s.SeriesAge; // Keep the old age if input was blank
        }

        System.out.print("Enter the number of episodes: ");
        String newEpisodes = input.nextLine();
        if (newEpisodes.isBlank()) newEpisodes = s.SeriesNumberOfEpisodes; // Keep old episodes if blank

        boolean updated = UpdateSeries(id, newName, newAge, newEpisodes);
        if (updated) {
            System.out.println("Update successful.");
        } else {
            System.out.println("Update failed.");
        }
    }

    public boolean DeleteSeries(String id) {
        SeriesModel s = SearchSeries(id);
        if (s == null) return false;
        return seriesList.remove(s);
    }

    public void DeleteSeriesInteractive() {
        System.out.println("\n--- Delete a series ---");
        System.out.print("Enter the series id to delete: ");
        String id = input.nextLine().trim();
        SeriesModel s = SearchSeries(id);
        if (s == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            return;
        }
        System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete. ");
        String confirm = input.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) {
            boolean removed = DeleteSeries(id);
            if (removed) {
                System.out.println("---");
                System.out.println("Series with Series Id: " + id + " WAS deleted!");
                System.out.println("---");
            } else {
                System.out.println("Delete failed unexpectedly.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    public void SeriesReport() {
        System.out.println("\n--- Print series report - 2025 ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series to display.");
            return;
        }
        for (int i = 0; i < seriesList.size(); i++) {  // WE ARE INCREMENTING
            SeriesModel s = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            System.out.println("---");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("---");
        }
    }

    public void ExitSeriesApplication() {  // IIE VARSITY COLLEGE
        System.out.println("Exiting application. Goodbye.");
        input.close();
    }

    
    public static boolean isValidAgeString(String raw) {
        try {
            int a = Integer.parseInt(raw);
            return (a >= 2 && a <= 18);
        } catch (NumberFormatException e) {
            return false;
        }
    }
    // THESE METHODS HELP US WITH TESTING. OPEN AI 
    public int getSeriesCount() {
        return seriesList.size();
    }
    public void addSeriesForTest(SeriesModel series) {
        seriesList.add(series);
    }
}
