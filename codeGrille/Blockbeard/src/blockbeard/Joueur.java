package blockbeard;



import blockbeard.armes.Cosmétique;
import blockbeard.armes.LameBleue;
import blockbeard.armes.LameRouge;
import blockbeard.armes.Lance;
import blockbeard.armes.Massue;

import blockbeard.armes.Objet;
import gadgets.BottesFusee;
import gadgets.Grappin;
import java.time.*;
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
    private LocalDateTime derniereConnexion;
            

    public Joueur() {
        this.gemmes = new PorteMonnaieGemme();
        this.pieces = new PorteMonnaiePiece();
        this.derniereConnexion = LocalDateTime.now() ;
        personnageJoueur = new Personnage(0, 0);
        
        this.listesObjetsDebloques = new HashMap<>();
        this.listesObjetsDebloques.put("Arme", new ArrayList<>());
        this.listesObjetsDebloques.put("Gadget", new ArrayList<>());
        this.listesObjetsDebloques.put("Cosmétique", new ArrayList<>());
        
        this.listesObjetsBloques = new HashMap<>();
        this.listesObjetsBloques.put("Arme", new ArrayList<>());
        this.listesObjetsBloques.put("Gadget", new ArrayList<>());
        this.listesObjetsBloques.put("Cosmétique", new ArrayList<>());
        
        this.listesObjetsBloques.get("Arme").add(new Lance()) ;
        this.listesObjetsBloques.get("Arme").add(new Massue()) ;
        this.listesObjetsBloques.get("Arme").add(new LameRouge()) ;
        this.listesObjetsBloques.get("Arme").add(new LameBleue()) ;
        
        this.listesObjetsDebloques.get("Arme").add(new Massue()) ;
        this.listesObjetsDebloques.get("Arme").add(new LameRouge()) ;
        this.listesObjetsDebloques.get("Gadget").add(new Grappin()) ;
        this.listesObjetsDebloques.get("Arme").add(new LameBleue()) ;
        
        this.listesObjetsBloques.get("Gadget").add(new Grappin()) ;
        this.listesObjetsBloques.get("Gadget").add(new BottesFusee()) ;
        
        this.listesObjetsBloques.get("Cosmétique").add(new Cosmétique(0));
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

    public int getNbObjetsTypeBloquees(String type){
        return listesObjetsBloques.get(type).size();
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

    
    public void acheterObjet(String type, Objet objet){

            this.listesObjetsBloques.get(type).remove(objet);
            this.listesObjetsDebloques.get(type).add(objet);

            gemmes.depenserGemmes(objet.getPrixGemme());    
    }
    
    
    
    public void reclamerObjet(String type, Objet objet){
            this.listesObjetsBloques.get(type).remove(objet);
            this.listesObjetsDebloques.get(type).add(objet);
    }

    public HashMap<String, ArrayList<Objet>> getListesObjetsDebloques() {
        return listesObjetsDebloques;
    }

    public HashMap<String, ArrayList<Objet>> getListesObjetsBloques() {
        return listesObjetsBloques;
    }
    
    
    

    

    public LocalDateTime getDerniereConnexion() {
        return derniereConnexion;
    }
    
    
    public void actualiserConnexion(){
        this.derniereConnexion = LocalDateTime.now() ;
    }

    @Override
    public String toString() {
        return "Pieces : " + this.getPieces().getSoldePiece() + "\n" +
                "Gemmes : " + this.getGemmes().getSoldeGemme() + "\n"+
                "Inventaire " + this.listesObjetsDebloques + "\n";
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
