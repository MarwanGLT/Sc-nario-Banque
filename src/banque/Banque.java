/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banque;

/**
 *
 * @author marwan
 */
public class Banque {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CompteBancaire c = new CompteBancaire();
        c.solde = -500;
        System.out.println("Solde : " + c.solde);

    }
    
}
