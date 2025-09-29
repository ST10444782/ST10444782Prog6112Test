/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */
public class RUNApplication {
    
    public class CricketRunsScoredDemo {
    public static void main(String[] args) {
        
        CricketRunsScored record1 = new CricketRunsScored("Wankhede Stadium", "Virat Kohli", 85);
        CricketRunsScored record2 = new CricketRunsScored("Eden Gardens", "Rohit Sharma", 120);

        // Print initial values
        System.out.println("Record 1:");
        System.out.println("Stadium: " + record1.getStadiumName());
        System.out.println("Batsman: " + record1.getBatsmanName());
        System.out.println("Runs Scored: " + record1.getTotalRunsScored());

        System.out.println("\nRecord 2:");
        System.out.println("Stadium: " + record2.getStadiumName());
        System.out.println("Batsman: " + record2.getBatsmanName());
        System.out.println("Runs Scored: " + record2.getTotalRunsScored());

        // Modify values using setters
        record1.setTotalRunsScored(90);
        record2.setStadiumName("M. Chinnaswamy Stadium");

        // Print updated values
        System.out.println("\nAfter Updates:");
        System.out.println("Record 1 Updated Runs: " + record1.getTotalRunsScored());
        System.out.println("Record 2 Updated Stadium: " + record2.getStadiumName());
    }
}
    
}
