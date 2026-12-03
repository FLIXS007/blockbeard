/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard;

import blockbeard.armes.Arme;
import blockbeard.armes.Epee;
import blockbeard.armes.LameBleue;
import blockbeard.armes.LameRouge;
import gadgets.BottesFusee;
import gadgets.Gadget;
import gadgets.Grappin;

/**
 *
 * @author daryl, yanis
 */
public class Personnage {
    private Arme armeEquipee ;
    private Gadget gadgetEquipe ;
    private int abscisse, ordonnee ;
    private Direction direction ;
    private PorteMonnaiePiece pieces ;

    
    
    public Personnage(int abscisse, int ordonnee) {
        this.armeEquipee = new LameBleue(150);
        this.gadgetEquipe = new Grappin(300);
        this.abscisse = abscisse;
        this.ordonnee = ordonnee;
        this.pieces = new PorteMonnaiePiece() ;
        this.direction = Direction.droite ;
    }
    
    

    public Arme getArmeEquipee() {
        return armeEquipee;
    }

    public void setArmeEquipee(Arme armeEquipee) {
        this.armeEquipee = armeEquipee;
    }
    


    public int getAbscisse() {
        return abscisse;
    }

    
    public int getOrdonnee() {
        return ordonnee;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setAbscisse(int abscisse) {
        this.abscisse = abscisse;
    }

    public void setOrdonnee(int ordonnee) {
        this.ordonnee = ordonnee;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    public PorteMonnaiePiece getPieces() {
        return pieces;
    }


    public Gadget getGadgetEquipe() {
        return gadgetEquipe;
    }

    public void setGadgetEquipe(Gadget gadgetEquipe) {
        this.gadgetEquipe = gadgetEquipe;
    }
     

    
}
