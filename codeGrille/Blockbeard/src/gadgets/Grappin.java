/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgets;

import blockbeard.Bloc;
import blockbeard.Direction;
import blockbeard.EnvironnementJeu;
import blockbeard.Personnage;
import blockbeard.TypeBloc;

/**
 * Ce gadget va detruire le bloc qui se trouve à 2 bloc du personnage et le replacer juste devant lui
 * @author ddjol
 */
public class Grappin extends Gadget {

    public Grappin(int prixGemme) {
        super(prixGemme);
        this.prixGemme = 300 ;
        this.prixPiece = 100 ;
        this.nomObjet = "Grappin" ;
    }

    
    
    
    
    
    @Override
    public void utiliser(EnvironnementJeu jeu, Personnage perso) {
        int abs = perso.getAbscisse() ;
        int ord = perso.getOrdonnee() ;
        
        if(perso.getDirection() == Direction.droite){
            if( (abs+2) < jeu.getNbColonnes() && jeu.grille[ord][abs+2] != null   ){
                if(jeu.grille[ord][abs+1] == null){
                    TypeBloc tb = jeu.grille[ord][abs+2].getType() ;
                    jeu.destruction(jeu.grille[ord][abs+2]);
                    jeu.grille[ord][abs+1] = new Bloc(abs+1, ord, tb);
                    jeu.chutesConsecutives(ord-1, abs+2);
                }
            } 
        }
        else if ( (abs-2) >= 0 && jeu.grille[ord][abs-2] != null && perso.getDirection() == Direction.gauche ){
            if(jeu.grille[ord][abs-1] == null){
                 TypeBloc tb = jeu.grille[ord][abs-2].getType() ;
                    jeu.destruction(jeu.grille[ord][abs-2]);
                    jeu.grille[ord][abs-1] = new Bloc(abs-1, ord, tb);
                    jeu.chutesConsecutives(ord-1, abs+2);
            }
            
        } 
        
         
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
}
