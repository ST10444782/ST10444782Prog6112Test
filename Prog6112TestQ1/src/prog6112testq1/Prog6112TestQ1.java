/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog6112testq1;

/**
 *
 * @author lab_services_student
 */
public class Prog6112TestQ1 {

    /**
     * @param args the command line arguments
     */
   

// Main class to manage and display the runs
public class BatsmanRuns {
    public static void main(String[] args) {
        // Create batsman objects with their runs
        Batsman jacquesKallis = new Batsman(5000, 3500, 6200);
        Batsman abDeVilliers = new Batsman(4200, 3900, 5200);
        Batsman hashimAmla = new Batsman(3800, 3700, 5000);

        // Print the total runs for each batsman
        System.out.println("Total runs scored by each batsman:");
        System.out.println("Jacques Kallis: " + jacquesKallis.getTotalRuns() + " runs");
        System.out.println("AB de Villiers: " + abDeVilliers.getTotalRuns() + " runs");
        System.out.println("Hashim Amla: " + hashimAmla.getTotalRuns() + " runs");

        // Find the batsman with the highest total runs
        Batsman[] batsmen = {jacquesKallis, abDeVilliers, hashimAmla};
        Batsman highestBatsman = jacquesKallis;
        String highestRuns = jacquesKallis.getTotalRuns();

        for (Batsman batsman : batsmen) {
            if (batsman.getTotalRuns() > highestRuns) {
                highestRuns = batsman.getTotalRuns();
                highestBatsman = batsman;
            }
        }

        // Print the batsman with the highest total runs
        System.out.println("Batsman with the highest runs: " + highestBatsman.getName() + " with " + highestRuns + " runs");
    }
}
    }
        
       
