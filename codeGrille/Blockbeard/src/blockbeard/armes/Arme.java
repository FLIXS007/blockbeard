/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package blockbeard.armes;

import blockbeard.Bloc;
import blockbeard.Direction;
import blockbeard.EnvironnementJeu;

/**
 * Design Pattern Strategy, cette interface sera implementée par toutes les classes des armes du jeu
 * qui redéfiniront la méthode attaquer()
 * @author ddjol
 */
public abstract class Arme extends Objet{
    protected int degats ;
    protected int prixPiece, prixGemme ;

    public Arme(int prixGemme) {
        super(prixGemme);
    }
    

    /*Prend en paramètre la position du bloc à détruire*/
    public abstract void attaquer(Bloc blocADetruire, EnvironnementJeu jeu ) ;
    
    
    public int getPrixPiece() {
        return this.prixPiece;
    }

    public int getPrixGemme() {
        return this.prixGemme;
    }

  

   
    
    
    
    
    
    
    
}
