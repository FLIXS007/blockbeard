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
    
    public BoutiqueMenu(Joueur joueur) {
        super(joueur);
        listesProduitsVendus = new HashMap<>();
        this.listesProduitsVendus.put("Arme", new ArrayList<>());
        this.listesProduitsVendus.put("Gadget", new ArrayList<>());
        this.listesProduitsVendus.put("Cosmétique", new ArrayList<>());
    }

    @Override
    public void genererProduitsVendus() {
        
        int indice_aleatoire;
        int choixType;
        String type = null;
        
        for(int i = 0; i<3; i++){
            choixType = (int) (1 + Math.random() * 3); 
            
            if(choixType == 1){
                type = "Arme";
            }
            else if(choixType == 2){
                type = "Gadget";     
            }
            else
                type= "Cosmétique";
            
            indice_aleatoire = (int) (Math.random() * joueur.getNbObjetsTypeDebloquees(type));
            
            this.listesProduitsVendus.get(type).add(joueur.getObjetBloque(type, indice_aleatoire));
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
            joueur.DebloquerObjet(type, objetVendu);
        }
    }
    
    
    
}
