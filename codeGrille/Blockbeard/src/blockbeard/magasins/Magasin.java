/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.magasins;

import blockbeard.Joueur;
import blockbeard.armes.Arme;
import blockbeard.armes.Objet;
import java.util.ArrayList;

/**
 *
 * @author yanis
 */
public abstract class Magasin {
    protected Joueur joueur;

    public Magasin(Joueur joueur) {
        this.joueur = joueur;
    }
    
    public abstract void genererProduitsVendus();
   
    abstract void vendre(Joueur joueur, Objet objetVendu);
    
    
}
