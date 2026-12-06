/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.magasins;

import blockbeard.Joueur;
import blockbeard.armes.Arme;
import blockbeard.armes.Objet;
import gadgets.Gadget;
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

    public ArrayList<Objet> getListeProduitsVendus() {
        return listeProduitsVendus;
    }

    @Override
    public void genererProduitsVendus() {
        int indice_aleatoire;
        int choixType;
        String type = null;
        int compteur = 0;
        
        while(compteur<3){
            choixType = (int) (1 + Math.random() * 2); 
            
            if(choixType == 1){
                type = "Arme";
            }
            else{
                type = "Gadget";     
            }
            
            indice_aleatoire = (int) (Math.random() * joueur.getNbObjetsTypeDebloquees(type));
            
            if(!this.listeProduitsVendus.contains(joueur.getObjetDebloque(type, indice_aleatoire))){
                this.listeProduitsVendus.add(joueur.getObjetDebloque(type, indice_aleatoire));
                compteur++;
            }
  
        }
    }

    @Override
    public void vendre(Joueur joueur, Objet objetVendu) {
        
        Arme armeVendue = null;
        Gadget gadgetVendu = null;
        
        if(objetVendu instanceof Arme){   
            armeVendue = (Arme) objetVendu;
        }
        else {
            gadgetVendu = (Gadget) objetVendu;
        }
        
        if (armeVendue != null && joueur.getPieces().getSoldePiece()> armeVendue.getPrixPiece()){
            joueur.getPieces().depenserPiece(armeVendue.getPrixPiece());
            joueur.getPersonnageJoueur().setArmeEquipee(armeVendue);
        }
        else if (gadgetVendu != null && joueur.getPieces().getSoldePiece()> gadgetVendu.getPrixPiece()){
            joueur.getPieces().depenserPiece(gadgetVendu.getPrixPiece());
            joueur.getPersonnageJoueur().setGadgetEquipe(gadgetVendu);
        }
        /*else{
            System.out.println("solde insuffisant (pièces)");
        }*/
    }
    
    
    
}
