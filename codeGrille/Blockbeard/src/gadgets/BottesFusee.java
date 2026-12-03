/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgets;

import blockbeard.Bloc;
import blockbeard.Direction;
import blockbeard.EnvironnementJeu;
import blockbeard.Personnage;

/**
 *gadget qui permet de sauter 2 blocs de hauteur
 * @author ddjol
 */
public class BottesFusee extends Gadget{

    
    
    public BottesFusee(int prixGemme) {
        super(prixGemme);
        this.prixGemme = 600 ;
        this.prixPiece = 110 ;
        this.nomObjet = "Botte Fusee" ;

    }

    
    
    
    
    
    
    @Override
    public void utiliser(EnvironnementJeu jeu, Personnage perso) {
        Direction directionPersonnage = perso.getDirection();
        
        int ordonnee = perso.getOrdonnee();
        int abscisse = perso.getAbscisse();
        int abscisseBloc = -1;
        int nouvelleOrdonnee = ordonnee-2;
        
        if (nouvelleOrdonnee >= 0) {
            if (directionPersonnage == Direction.droite && abscisse < jeu.getNbColonnes() - 1) {
                abscisseBloc = abscisse + 1;
            } else if (directionPersonnage == Direction.gauche && abscisse > 0) {
                abscisseBloc = abscisse - 1;
            }

            if (abscisseBloc != -1) {
                Bloc bloc = jeu.getCase(abscisseBloc, ordonnee);
                ordonnee-= 2;

                if (bloc != null && jeu.getCase(abscisseBloc, ordonnee) == null && jeu.getCase(abscisseBloc, ordonnee+1) != null ) {
                    perso.setAbscisse(abscisseBloc);
                    perso.setOrdonnee(ordonnee);
                }
            }
        }
    }
    
}
