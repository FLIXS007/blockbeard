/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard.armes;

/**
 *
 * @author yanis
 */
public abstract class Outil extends Objet{
    protected int prixPiece;

    public Outil(int prixGemme, int prixPiece) {
        super(prixGemme);
        this.prixPiece = prixPiece;
    }

    public int getPrixPiece() {
        return prixPiece;
    }
    
    
}
