/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.armes;

import blockbeard.Bloc;
import blockbeard.EnvironnementJeu;

/**
 *
 * @author ddjol
 */
public class Massue extends Arme {
    public Massue(int prixGemmes) {
        super(prixGemmes);
        degats = 35 ; 
        int prixPiece = 0 ;
        int prixGemme = 350 ;
        this.nomObjet = "Massue" ;
         
    }
    
    
    
    
    @Override
    public void attaquer(Bloc blocADetruire, EnvironnementJeu jeu) {
        if (blocADetruire != null) {
            blocADetruire.setPtsVie(blocADetruire.getPtsVie() - this.degats);
            if(blocADetruire.getPtsVie()<= 0){
                jeu.destructionCombo(blocADetruire) ;
            }
        }      
        
    }
}
