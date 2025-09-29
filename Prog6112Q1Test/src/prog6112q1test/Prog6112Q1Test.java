/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog6112q1test;
 import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Prog6112Q1Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        


        // Define stadium names
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        
        int[][] runs = {
            {5000, 3500, 6200}, 
            {3800, 3700, 5000}, 
            {4200, 3900, 5200}  
        };

      // Array
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};

        
        Scanner scanner = new Scanner(System.in);

        // Display runs scored by each batsman at each stadium
        System.out.println("RUNS SCORED REPORT");
        System.out.println("------------------");
        for (int i = 0; i < batsmen.length; i++) {
            System.out.println(batsmen[i] + " runs scored at:");
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println(stadiums[j] + ": " + runs[i][j]);
            }
            System.out.println();
        }

        
        int[] totalRunsEachStadium = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                totalRunsEachStadium[j] += runs[i][j];
            }
        }

        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("------------------");
        String[] totalRunsPerStadium = null;
        for (int j = 0; j < stadiums.length; j++) {
            System.out.println(stadiums[j] + ": " + totalRunsPerStadium[j]);
        }

       
        int maxRuns = totalRunsPerStadium[0];
        String stadiumWithMostRuns = stadiums[0];
        for (int j = 1; j < stadiums.length; j++) {
            if (totalRunsPerStadium[j] > maxRuns) {
                maxRuns = totalRunsPerStadium[j];
                stadiumWithMostRuns = stadiums[j];
            }
        }

      
        System.out.println("------------------");
        System.out.println("STADIUM WITH THE MOST RUNS: " + stadiumWithMostRuns);
    }
}
    
    

// Refernce List


// Farrell, J.,2023. java Progamming.Boston: Cengage.
// W3Schools, 2025. Java ArrayList.[Online] Available at https://www.w3schools.com/java/java_constructors.asp


