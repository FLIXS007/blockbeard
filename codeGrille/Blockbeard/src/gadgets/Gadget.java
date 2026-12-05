/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgets;

import blockbeard.EnvironnementJeu;
import blockbeard.Personnage;
import blockbeard.armes.Objet;
import blockbeard.armes.Outil;

/**
 *
 * @author ddjol
 */
public abstract class Gadget extends Outil{


    
    
    public Gadget(int prixGemme, int prixPiece){
        super(prixGemme, prixPiece);
    }
    
    
    
    public abstract void utiliser(EnvironnementJeu jeu, Personnage P) ;
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
