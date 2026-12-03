/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.armes;

/**
 *
 * @author yanis
 */
public abstract class Objet {
    protected String nomObjet ;
    protected int prixGemme ;

    public Objet(int prixGemme) {
        this.prixGemme = prixGemme;
    }

    public int getPrixGemme() {
        return prixGemme;
    }

    @Override
    public String toString() {
        return  "nom : " + nomObjet ;
    }
    
    
    
    
    
    
    
    
    
}
