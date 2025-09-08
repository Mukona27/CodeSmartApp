/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;
import java.util.Scanner;

public class series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("***************");
        SeriesModel series = new SeriesModel();

        System.out.print("Enter the series id: ");
        series.seriesId = scanner.nextLine();

        System.out.print("Enter the series name: ");
        series.seriesName = scanner.nextLine();

        System.out.print("Enter the series age restriction: ");
        String ageInput = scanner.nextLine();
        while (!isValidAge(ageInput)) {
            System.out.print("Please re-enter the series age >> ");
            ageInput = scanner.nextLine();
        }
        series.seriesAge = ageInput;

        System.out.print("Enter the number of episodes for " + series.seriesName + ": ");
        series.seriesNumberOfEpisodes = scanner.nextLine();

        seriesList.add(series);
        System.out.println("Series processed successfully!!!");
    }

    private boolean isValidAge(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            System.out.println("You have entered an incorrect series age!!!");
            return false;
        }
    }

    public void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) {
                printSeriesDetails(s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("---");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("---");
        }
    }

    private void printSeriesDetails(SeriesModel s) {
        System.out.println("---");
        System.out.println("SERIES ID: " + s.seriesId);
        System.out.println("SERIES NAME: " + s.seriesName);
        System.out.println("SERIES AGE RESTRICTION: " + s.seriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + s.seriesNumberOfEpisodes);
        System.out.println("---");
    }

    public void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                s.seriesName = scanner.nextLine();

                System.out.print("Enter the age restriction: ");
                String ageInput = scanner.nextLine();
                while (!isValidAge(ageInput)) {
                    System.out.print("Please re-enter the series age >> ");
                    ageInput = scanner.nextLine();
                }
                s.seriesAge = ageInput;

                System.out.print("Enter the number of episodes: ");
                s.seriesNumberOfEpisodes = scanner.nextLine();

                found = true;
                System.out.println("Series updated successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Series with id " + id + " not found.");
        }
    }

    public void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("---");
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                    System.out.println("---");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with id " + id + " not found.");
        }
    }

    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }

        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel s = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            printSeriesDetails(s);
        }
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }

    public void displayMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*****************************************************");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
    }
}