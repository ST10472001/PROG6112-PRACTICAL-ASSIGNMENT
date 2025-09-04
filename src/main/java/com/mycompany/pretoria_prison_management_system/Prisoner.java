/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pretoria_prison_management_system;

/**
 *
 * @author lab_services_student
 */
public class Prisoner {
    //declaration of attributes
    public String PrisonerId; 
    public String PrisonerSurname; 
    public String PrisonerAge; 
    public String PrisonerCrime; 
    public String ServeYears; 
    
    //constauctor to initialize a prisinor object
    public Prisoner(String PrisonerId, String PrisonerSurname, String PrisonerAge, String PrisonerCrime, String ServeYears) {
        this.PrisonerId = PrisonerId;
        this.PrisonerSurname = PrisonerSurname;
        this.PrisonerAge = PrisonerAge;
        this.PrisonerCrime = PrisonerCrime;
        this.ServeYears = ServeYears;
    }
    
}
