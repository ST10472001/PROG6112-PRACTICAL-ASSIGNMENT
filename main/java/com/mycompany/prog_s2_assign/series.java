/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog_s2_assign;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class series {
    //declaring class variables
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    
    public static void startingMenu(){
        //initial display
        System.out.println("LATEST SERIES - 2025");
        System.out.println("******************************");
        //call method with all the functionalities
        optionsMenu();
    
    }
    
    public static void optionsMenu(){
        //main prompt
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        String choice = scanner.nextLine();
        //menu with different options
        if (choice.equals("1")) {
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");

            int selection = scanner.nextInt();
        
            //perform the actions that was chosen
            switch (selection) {
                case 1: 
                    capture();//launch method
                    optionsMenu();//open doors for another action to take place
                    break;
                case 2:
                    searchSeries();
                    optionsMenu();
                    break;
                case 3:
                    updateSeries();
                    optionsMenu();        
                    break;
                case 4:
                    deleteSeries();
                    optionsMenu();        
                    break;
                case 5:
                    seriesReport();
                    optionsMenu();
                    break;
                case 6:
                    System.out.println("EXITING APPLICATION! Thank you");
                    exitSeriesApplication();
                    break;    
                default:
                    System.out.println("Sorry but you've inserted the wrong number.try again");
                    optionsMenu();
                    break;
            }
        }
        else {
            System.out.println("Thank you.");
            exitSeriesApplication();
        }
        
    }
    
    public static void capture(){
        //display
        System.out.println("CAPTURE A NEW SERIES" +
                            "\n*******************************");
        System.out.print("Enter the series id: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        System.out.print("Enter the series name: ");//get name
        String name = scanner.nextLine();
        
        String age = null;//initialize age
        boolean accept = false;
        while(!accept){
        
        System.out.print("Enter the series age restriction(BETWEEN 2 AND 18): ");//get age
        age = scanner.nextLine();
        scanner.nextLine();
        if (age.matches("\\d+")) {//makes sure age input consists of only digits
            int ageInt = Integer.parseInt(age);
            if (ageInt >= 2 && ageInt <= 18){//only allows ages between 2 and 18
            String Strage = String.valueOf(ageInt);    
            accept = true;//flag to exit while loop
            }
            else {
            System.out.println("You have entered an incorrect series age!!!");
            System.out.println("Please re-enter the series age");
            }
        }
        else {
            System.out.println("You have entered an incorrect series age - SHOULD NOT CONTAIN LETTERS!!!");
            System.out.println("Please re-enter the series age");
        }
    }    
        
        System.out.print("Enter the number of episodes for " + name + ": ");//get episodes
        String episodes = scanner.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));//compile the gathered information in a new space in the array
        System.out.println("Series processed successfully!!!");
    }
    
    public static void searchSeries() {
        System.out.print("Enter the series id to search: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        for (SeriesModel s : seriesList) {//compares input id with id in array space
            if (s.SeriesId.equals(id)) {
                //display
                System.out.println("===============================");
                System.out.println("SERIES ID: " + id);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("===============================");
            }
            else {
                //display
                System.out.println("===============================");
                System.out.println("Series with Series Id: " + id + " was not found!");
                System.out.println("===============================");
            }
        }
    }
    
    public static void updateSeries() {
        System.out.print("Enter the series id to update: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        for (SeriesModel s : seriesList) {//compare input id with id in array space
            if (s.SeriesId.equals(id)) {
                System.out.print("Enter the series name: ");//update name
                s.SeriesName = scanner.nextLine();

                String age = null;
                boolean accept = false;
                while(!accept){
        
                    System.out.print("Enter the series age restriction(BETWEEN 2 AND 18): ");//update age
                    age = scanner.nextLine();
                    //algorithm to validate updated age
                    if (age.matches("\\d+")) {
                        int ageInt = Integer.parseInt(age);
                        if (ageInt >= 2 && ageInt <= 18){
                            String Strage = String.valueOf(ageInt); 
                            s.SeriesAge = Strage;
                            accept = true;
                        }
                        else {
                            System.out.println("You have entered an incorrect series age!!!");
                            System.out.println("Please re-enter the series age");
                        }
                    }
                    else {
                        System.out.println("You have entered an incorrect series age - SHOULD NOT CONTAIN LETTERS!!!");
                        System.out.println("Please re-enter the series age");
                    }
                }

                System.out.print("Enter the number of episodes: ");//update episodes
                s.SeriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("Series updated successfully.");
            }
            else {
            System.out.println("Series with Series Id: " + id + " was not found!");
            }
        }
    }
    
    public static void deleteSeries() {
        System.out.print("Enter the series id to delete: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        for (SeriesModel s : seriesList) {//compare input id with id in array space
            if (s.SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Enter y(for Yes) to delete: ");//confirm or deny prompt
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);//deletes series
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                    break;
                }
                else {
                    System.out.println("Delete cancelled.");
                }
            }
            else {
                System.out.println("Series with Series Id: " + id + " was not found!");
            }
        }
    }
    
    public static void seriesReport() {
        int index = 1;
        for (SeriesModel s : seriesList) {//displays all information within the array
            System.out.println("Series " + index++);
            System.out.println("================================");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("================================");
        }
        scanner.nextLine();
    }
    
    public static void exitSeriesApplication() {//terminates the application
        System.exit(0);
    }    
}
