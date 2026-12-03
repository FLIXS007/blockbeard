package blockbeard;


import blockbeard.armes.Arme;
import blockbeard.armes.Cosmétique;
import blockbeard.armes.Lance;
import blockbeard.armes.Objet;
import java.util.ArrayList;
import java.util.HashMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yanis
 */
public class Joueur {
    private HashMap<String, ArrayList<Objet>> listesObjetsDebloques;
    private HashMap<String, ArrayList<Objet>> listesObjetsBloques;
    private PorteMonnaieGemme gemmes;
    private PorteMonnaiePiece pieces;
    private Personnage personnageJoueur;

    public Joueur() {
        this.gemmes = new PorteMonnaieGemme();
        this.pieces = new PorteMonnaiePiece();
        personnageJoueur = new Personnage(0, 0);
        
        this.listesObjetsDebloques = new HashMap<>();
        this.listesObjetsDebloques.put("Arme", new ArrayList<>());
        this.listesObjetsDebloques.put("Gadget", new ArrayList<>());
        this.listesObjetsDebloques.put("Cosmétique", new ArrayList<>());
        
        this.listesObjetsBloques = new HashMap<>();
        this.listesObjetsBloques.put("Arme", new ArrayList<>());
        this.listesObjetsBloques.put("Gadget", new ArrayList<>());
        this.listesObjetsBloques.put("Cosmétique", new ArrayList<>());
        
        this.listesObjetsBloques.get("Arme").add(new Lance(100));
    }
    
    public Objet getObjetDebloque(String type, int indice){
        return listesObjetsDebloques.get(type).get(indice);
    }
    
    public Objet getObjetBloque(String type, int indice){
        return listesObjetsBloques.get(type).get(indice);
    }
    
    public Objet getGadgetDebloquee(int indice){
        return listesObjetsDebloques.get("Arme").get(indice);
    }
    
    public int getNbObjetsTypeDebloquees(String type){
        return listesObjetsDebloques.get(type).size();
    }

    public PorteMonnaieGemme getGemmes() {
        return gemmes;
    }

    public PorteMonnaiePiece getPieces() {
        return pieces;
    }

    public Personnage getPersonnageJoueur() {
        return personnageJoueur;
    }

    
    public void DebloquerObjet(String type, Objet objet){

            this.listesObjetsBloques.get(type).remove(objet);
            this.listesObjetsDebloques.get(type).add(objet);

            gemmes.depenserGemmes(objet.getPrixGemme());    
    }
    
    
    
    
    
    
    
}
