/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */public class CricketRunsScored extends CricketClass {
    public CricketRunsScored(String stadiumName, String batsmanName, int totalRunsScored) {
        super(stadiumName, batsmanName, totalRunsScored);
    }

    // Method to print the report
    public void printReport() {
        System.out.println("Cricket Match Report:");
        System.out.println("Batsman: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs Scored: " + getRuns());
    }
}