/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.armes;

import blockbeard.Bloc;
import blockbeard.EnvironnementJeu;
import blockbeard.TypeBloc;

/**
 *Arme qui fait des dégats supplémentaires au blocs de couleur rouge
 * @author ddjol
 */
public class LameRouge extends Arme{

    public LameRouge(int prixGemmes) {
        super(prixGemmes);
        degats = 20 ; 
        int prixPiece = 0 ;
        int prixGemme = 150 ;
        this.nomObjet = "Lame Rouge" ;
         
    }
    
    
    
    
    @Override
    public void attaquer(Bloc blocADetruire, EnvironnementJeu jeu) {
        if (blocADetruire != null) {
            if(blocADetruire.getType() == TypeBloc.Rouge){
                blocADetruire.setPtsVie(blocADetruire.getPtsVie() - 35);
                if(blocADetruire.getPtsVie()<= 0){
                    jeu.destructionCombo(blocADetruire) ;
                }
            } else {
                blocADetruire.setPtsVie(blocADetruire.getPtsVie() - this.degats);
                if(blocADetruire.getPtsVie()<= 0){
                    jeu.destructionCombo(blocADetruire) ;
                }
            }

            
        }      
        
    }
    
    
    
    
    
    
    
    
    
}
