/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pretoria_prison_management_system;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Processing {
    //declaring class variables
    static ArrayList<Prisoner> seriesList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    
    
    public static void startingMenu(){
        //initial display
        System.out.println("ROSTER");
        System.out.println("******************************");
        optionsMenu();//call method with all the functionalities
    
    }
    
    public static void optionsMenu(){
        //main prompt
        System.out.println("Enter (1) to launch roster or any other key to exit");
        
        String choice = scanner.nextLine();
        //perform the actions that was chosen
        if (choice.equals("1")) {
            System.out.println("Select an action to take:");
            System.out.println("(1) Add new prisoner.");
            System.out.println("(2) Search for a prisoner.");
            System.out.println("(3) Eject a prisoner.");
            System.out.println("(4) Display all prisoners - 2025.");
            System.out.println("(5) Exit Application.");

            int selection = scanner.nextInt();
        
            //perform the actions that was chosen
            switch (selection) {
                case 1: 
                    capture();//launch method
                    optionsMenu();//open doors for another action to take place
                    break;
                case 2:
                    searchPrisoner();
                    optionsMenu();
                    break;
                case 3:
                    deletePrisoner();
                    optionsMenu();        
                    break;
                case 4:
                    Report();
                    optionsMenu();        
                    break;
                case 5:
                    System.out.println("EXITING APPLICATION! Thank you");
                    exitApplication();
                    break;    
                default:
                    System.out.println("Sorry but you've inserted the wrong number.try again");
                    optionsMenu();
                    break;
            }
        }
        else {
            System.out.println("Thank you.");
            exitApplication();
        }
        
    }
    
    public static void capture(){
        //display
        System.out.println("ENROLL PRISONER" +
                            "\n*******************************");
        System.out.print("Enter the prisoner's id: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        System.out.print("Enter the prisoner's surname: ");//get surname
        String surname = scanner.nextLine();
        
        String age = null;//initialize age
        boolean accept = false;
        while(!accept){
        
            System.out.print("Enter the prisoner's age(IN DIGITS): ");//get age
            age = scanner.nextLine();
            scanner.nextLine();
            if (age.matches("\\d+")) {//makes sure age input consists of only digits
                accept = true;//flag to exit while loop
            }
            else {
                System.out.println("You have entered an incorrect prisoner age - SHOULD NOT CONTAIN LETTERS!!!");
                System.out.println("Please re-enter the prisoner's age");
            }
        }    
        
        System.out.print("Enter the prisoner's crime: ");//get crime
        String crime = scanner.nextLine();
        
        String years = null;//initialize years
        boolean proceed = false;
        while(!proceed){
        
            System.out.print("Enter the total years the prisoner must serve(IN DIGITS): ");//get years
            years = scanner.nextLine();
            scanner.nextLine();
            if (years.matches("\\d+")) {//makes sure years input consists of only digits
                proceed = true;
            }
            else {
                System.out.println("You have entered the incorrect prisoner due years - SHOULD NOT CONTAIN LETTERS!!!");
                System.out.println("Please re-enter the prisoner's due years");
            }
        } 

        seriesList.add(new Prisoner(id, surname, age, crime, years));//compile the gathered information in a new space in the array
        System.out.println("PRISONER ENROLLED SUCCESSFULLY!!!");
    }
    
    public static void searchPrisoner() {
        System.out.print("Enter prisoner id to search: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        for (Prisoner p : seriesList) {//compares input id with id in array space
            if (p.PrisonerId.equals(id)) {
                //display
                System.out.println("===============================");
                System.out.println("PRISONER ID: " + id);
                System.out.println("PRISONER SURNAME: " + p.PrisonerSurname);
                System.out.println("PRISONER AGE: " + p.PrisonerAge);
                System.out.println("CRIME COMMITTED: " + p.PrisonerCrime);
                System.out.println("TOTAL SENTENCED YEARS: " + p.ServeYears);
                System.out.println("===============================");
            }
            else {
                //display
                System.out.println("===============================");
                System.out.println("Prisoner with prisoner Id: " + id + " was not found!");
                System.out.println("===============================");
            }
        }
    }
    
    public static void deletePrisoner() {
        System.out.print("Enter the id of the prisoner you would like to eject: ");//get id
        String id = scanner.nextLine();
        scanner.nextLine();
        for (Prisoner p : seriesList) {//compares input id with id in array space
            if (p.PrisonerId.equals(id)) {
                System.out.print("Are you sure you want to eject prisoner " + id + " from the system? Enter y(for Yes) to delete: ");//confirm or deny prompt
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(p);//remove prisoner
                    System.out.println("Prisoner: " + id + " WAS ejected!");
                    break;
                }
                else {
                    System.out.println("action cancelled.");
                }
            }
            else {
                System.out.println("Prisoner: " + id + " was not found!");
            }
        }
    }
    
    public static void Report() {
        int index = 1;
        for (Prisoner p : seriesList) {//displays all information within the array
            System.out.println("Series " + index++);
            System.out.println("================================");
            System.out.println("PRISONER ID: " + p.PrisonerId);
                System.out.println("PRISONER SURNAME: " + p.PrisonerSurname);
                System.out.println("PRISONER AGE: " + p.PrisonerAge);
                System.out.println("CRIME COMMITTED: " + p.PrisonerCrime);
                System.out.println("TOTAL SENTENCED YEARS: " + p.ServeYears);;
            System.out.println("================================");
        }
        scanner.nextLine();
    }
    
    public static void exitApplication() {//terminates the application
        System.exit(0);
    }
    
}
