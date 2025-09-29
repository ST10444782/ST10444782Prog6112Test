/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import prog6112.test.*;

/**
 *
 * @author lab_services_student
 */
public class Prog6112Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        // Create a CricketRunsScored object
        CricketRunsScored record1 = new CricketRunsScored("Wankhede Stadium", "Virat Kohli", 85) {};
        
        // Call printReport to display the details
        record1.printReport();

        // Update some values and print again
        record1.setTotalRunsScored(90);
        record1.setStadiumName("M. Chinnaswamy Stadium");
        System.out.println("\nUpdated Report:");
        record1.printReport();

        // Create another record for demonstration
        CricketRunsScored record2 = new CricketRunsScored("Eden Gardens", "Rohit Sharma", 120) {};
        System.out.println("\nSecond Record:");
        record2.printReport();
    }
}
        

        
        
        
    
    

