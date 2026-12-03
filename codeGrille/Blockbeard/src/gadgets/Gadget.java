/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgets;

import blockbeard.EnvironnementJeu;
import blockbeard.Personnage;
import blockbeard.armes.Objet;

/**
 *
 * @author ddjol
 */
public abstract class Gadget extends Objet {
    protected int prixPiece, prixGemme ;

    
    
    public Gadget(int prixGemme){
        super(prixGemme);
    }
    
    
    
    public abstract void utiliser(EnvironnementJeu jeu, Personnage P) ;
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
