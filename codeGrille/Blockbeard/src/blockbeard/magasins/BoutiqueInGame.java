/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.magasins;

import blockbeard.Joueur;
import blockbeard.armes.Arme;
import blockbeard.armes.Cosmétique;
import blockbeard.armes.Objet;
import blockbeard.armes.Outil;
import java.util.ArrayList;

/**
 *
 * @author yanis
 */
public class BoutiqueInGame extends Magasin{
    private ArrayList<Objet> listeProduitsVendus;
        
    public BoutiqueInGame(Joueur joueur) {
        super(joueur);
        listeProduitsVendus = new ArrayList<>();
    }

    @Override
    void genererProduitsVendus() {
        int indice_aleatoire;
        int choixType;
        String type = null;
        
        for(int i = 0; i<3; i++){
            choixType = (int) (1 + Math.random() * 2); 
            
            if(choixType == 1){
                type = "Arme";
            }
            else{
                type = "Gadget";     
            }
            
            indice_aleatoire = (int) (Math.random() * joueur.getNbObjetsTypeDebloquees(type));
            
            this.listeProduitsVendus.add(joueur.getObjetDebloque(type, indice_aleatoire));
        }
    }

    @Override
    public void vendre(Joueur joueur, Objet objetVendu) {
        if(joueur.getPieces().getSoldePiece()> objetVendu.getPrixGemme() && objetVendu instanceof Outil){   
            Outil outilVendu = (Outil) objetVendu;
            joueur.getPieces().depenserPiece(outilVendu.getPrixPiece());
            //joueur.getPersonnageJoueur().setOutilEquipee(outilVendu);
        }
    }
    
    
    
}
