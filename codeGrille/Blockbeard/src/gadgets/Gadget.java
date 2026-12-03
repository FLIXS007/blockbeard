/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgets;

import blockbeard.EnvironnementJeu;
import blockbeard.Personnage;

/**
 *
 * @author ddjol
 */
public abstract class Gadget {
    protected int prixPiece, prixGemme ;
    protected boolean debloque  ;
    
    
    public Gadget(){
        this.debloque = false ;
    }
    
    
    
    public abstract void utiliser(EnvironnementJeu jeu, Personnage P) ;
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
