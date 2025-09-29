/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */
public class BatsManRuns {
    
     class Batsman {
    private int kingsmead;
    private int stGeorges;
    private int Wanderers;

    public Batsman(int kingsmead, int stGeorges, int wanderers) {
        this.kingsmead = kingsmead;
        this.stGeorges = stGeorges;
        this.Wanderers = Wanderers;
    }

    public int getTotalRuns() {
        return kingsmead + stGeorges + wanderers;
    }

    public String getName() {
        return this.toString().split("@")[0].replace("Batsman", "").trim();
    }
}
         
         
         
    
} 
    
}
