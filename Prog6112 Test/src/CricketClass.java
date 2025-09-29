
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */

    
/**
 *
 * @author lab_services_student
 */
public abstract class CricketClass  {
    protected String stadiumName;
    protected String batsmanName;
    protected int totalRunsScored;

    // Constructor
    public CricketClass(String stadiumName, String batsmanName, int totalRunsScored) {
        this.stadiumName = stadiumName;
        this.batsmanName = batsmanName;
        this.totalRunsScored = totalRunsScored;
    }

    // Implementing ICricket methods
    public String getBatsman() {
        return batsmanName;
    }

    public String getStadium() {
        return stadiumName;
    }

    public int getRuns() {
        return totalRunsScored;
    }

    // Setters
    public void setStadiumName(String stadiumName) {
        this.stadiumName = stadiumName;
    }

    public void setBatsmanName(String batsmanName) {
        this.batsmanName = batsmanName;
    }

    public void setTotalRunsScored(int totalRunsScored) {
        this.totalRunsScored = totalRunsScored;
    }
}