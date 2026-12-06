/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.magasins;

import blockbeard.Joueur;
import blockbeard.armes.Arme;
import blockbeard.armes.Cosmétique;
import blockbeard.armes.Objet;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author yanis
 */
public class BoutiqueMenu extends Magasin{
    
    private HashMap<String, ArrayList<Objet>> listesProduitsVendus;
    
    
    /*
    *Cette méthode permet de créer la boutique du menu où le joueur pourra
    *débloquer des armes, gadgets et cosmétiques en échange de gemmes.
    *
    *@params Joueur Il s'agit du joueur accédant au magasin
    */
    public BoutiqueMenu(Joueur joueur) {
        super(joueur);
        listesProduitsVendus = new HashMap<>();
        this.listesProduitsVendus.put("Arme", new ArrayList<>());
        this.listesProduitsVendus.put("Gadget", new ArrayList<>());
        this.listesProduitsVendus.put("Cosmétique", new ArrayList<>());
    }
    
    /*
    * Cette méthode permet d'obtenir la liste des produits vendus
    */
    public HashMap<String, ArrayList<Objet>> getListesProduitsVendus() {
        return listesProduitsVendus;
    }
    
    
    /*
    *Cette méthode permet de générer la liste des produits vendus. La boitique
    *vend 3 armes, 3 gadgets et 3 cosmétiques. Ces objets sont choisis
    *aléatoirement.
    */
    @Override
    public void genererProduitsVendus() {
        
        int indice_aleatoire;
        int compteur = 0;
        int choixType;
        String type = null;
        
        while(compteur<3){
            choixType = (int) (1 + Math.random() * 3); 
            
            if(choixType == 1){
                type = "Arme";
            }
            else if(choixType == 2){
                type = "Gadget";     
            }
            else
                type= "Cosmétique";
            
            indice_aleatoire = (int) (Math.random() * joueur.getNbObjetsTypeBloquees(type));
            
            
            if(!this.listesProduitsVendus.get(type).contains(joueur.getObjetBloque(type, indice_aleatoire))){
                this.listesProduitsVendus.get(type).add(joueur.getObjetBloque(type, indice_aleatoire));
                compteur++;
            }
            
        }
    }

    @Override
    public void vendre(Joueur joueur, Objet objetVendu) {
        if(joueur.getGemmes().getSoldeGemme() > objetVendu.getPrixGemme()){
            String type;
            if (objetVendu instanceof Arme) {
                type = "Arme";
            } else if (objetVendu instanceof Cosmétique) {
                type = "Cosmétique";
            } else {
                type = "Gadget";
            }
            joueur.acheterObjet(type, objetVendu);
        }
        /*
        else{
            System.out.println("solde insuffisant (gemmes)");
        }*/
    }
    
    
    
}
