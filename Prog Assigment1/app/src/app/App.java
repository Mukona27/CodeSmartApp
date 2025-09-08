/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import java.util.Scanner;//We import scanner if we want user input
//Main application class
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//create scanner object for input
        series seriesApp = new series();//Create instance of series class(handles series management)
// Welcome message
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*****************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();//Read first user input
// Exit if user does not enter 1
        if (!input.equals("1")) {
            System.out.println("Exiting...");
            
            return;
        }
//Main program loop
        while (true) {
            seriesApp.displayMenu();//Show the menu options
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();// get user choice
            //Handles menu options
            switch (choice) {
                case "1":
                    seriesApp.captureSeries();//Add a new series
                    break;
                case "2":
                    seriesApp.searchSeries();// Search for a series
                    break;
                case "3":
                    seriesApp.updateSeries();//update existing series details
                    break;
                case "4":
                    seriesApp.deleteSeries();//delete a series
                    break;
                case "5":
                    seriesApp.seriesReport();//display all series in a report
                    break;
                case "6":
                    seriesApp.exitSeriesApplication();//Exit method from series class
                    break;
                default:
                    System.out.println("Invalid option. Try again.");//Handle invalid
            }

            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            input = scanner.nextLine();
            if (!input.equals("1")) {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}
