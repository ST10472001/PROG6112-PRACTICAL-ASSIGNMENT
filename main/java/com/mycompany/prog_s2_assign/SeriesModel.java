/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog_s2_assign;




/**
 *
 * @author lab_services_student
 */
public class SeriesModel {
    //declaration of attributes
    public String SeriesId; 
    public String SeriesName; 
    public String SeriesAge; 
    public String SeriesNumberOfEpisodes; 
    
    //contructor to initialize a series object
    public SeriesModel(String SeriesId, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes) {
        this.SeriesId = SeriesId;
        this.SeriesName = SeriesName;
        this.SeriesAge = SeriesAge;
        this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
    }
}
