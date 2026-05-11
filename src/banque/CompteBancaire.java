package banque;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marwan
 */
public class CompteBancaire {
    private float solde;
    private String name;
    
    public CompteBancaire(){
         solde=0;
    }
    
    public float getSolde() {
        return solde;
    }
    
    public void setSolde(float solde){
        if (solde < 0) {
        System.out.println("Vous ne pouvez pas mettre de valeur en dessous de 0 !");
        } else {
            this.solde = solde;
        }   
    }
    
    public String getNom() {
        return name;
    }
    
    public void setNom(String name){
        if (name.equals("")) {
            System.out.println("Entre un nom valide !");
        } else {
            this.name = name;
        }
    
    }
}

