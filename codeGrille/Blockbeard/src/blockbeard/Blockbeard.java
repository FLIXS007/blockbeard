/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package blockbeard;

import blockbeard.magasins.BoutiqueInGame;
import blockbeard.magasins.BoutiqueMenu;
import com.sun.management.VMOption;

/**
 *
 * @author yanis
 */
public class Blockbeard {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //TESTS
        /*
        EnvironnementJeu jeu = new EnvironnementJeu(4, 4);
        System.out.println(jeu);
        jeu.creerBloc();
        jeu.grille[0][0] = new Bloc(0, 0, TypeBloc.Bleu);
        System.out.println(jeu);
        jeu.chuteBloc(jeu.grille[0][0]);
        jeu.grille[2][0] = new Bloc(0, 2, TypeBloc.Rouge);
        System.out.println(jeu);
        jeu.pousserBloc(jeu.grille[3][0], Direction.droite);
        System.out.println(jeu);
        jeu.pousserBloc(jeu.grille[3][1], Direction.gauche);
        System.out.println(jeu);
        jeu.pousserBloc(jeu.grille[3][0], Direction.gauche);
        System.out.println(jeu);
        
        for(int i = 1; i<4; i++){
            jeu.grille[3][i] = new Bloc(i, 3, TypeBloc.Bleu);
        }
        for(int j = 1; j<3; j++){
            jeu.grille[j][1] = new Bloc(1, j, TypeBloc.Bleu);
        }
        jeu.grille[0][1] = new Bloc(1, 0, TypeBloc.Rouge);
        jeu.grille[1][1] = new Bloc(1, 1, TypeBloc.Rouge);
        System.out.println(jeu);
        jeu.destructionCombo(jeu.grille[3][1]);
        System.out.println(jeu);
        for(int i = 1; i<4; i++){
            jeu.grille[3][i] = new Bloc(i, 3, TypeBloc.Bleu);
        }
        for(int j = 1; j<2; j++){
            jeu.grille[j][1] = new Bloc(1, j, TypeBloc.Bleu);
        }
        System.out.println(jeu);
        
        jeu.destructionCombo(jeu.grille[3][1]);
        System.out.println(jeu);
        
        for(int j = 1; j<2; j++){
            jeu.grille[j][1] = new Bloc(1, j, TypeBloc.Bleu);
        }
        System.out.println(jeu);
        jeu.destructionCombo(jeu.grille[1][1]);
        System.out.println(jeu);
        
         */
 /* TEST ARMES */
 /*
        /* TEST ARMES ET PORTE MONNAIE*/
        //EnvironnementJeu jeu2 = new EnvironnementJeu(4, 4);
        //System.out.println(jeu2);
        /*
        jeu2.grille[3][0] = new Bloc(0, 3, TypeBloc.Bleu);
        jeu2.grille[3][1] = new Bloc(1, 3, TypeBloc.Rouge);
        jeu2.grille[2][0] = new Bloc(0, 2, TypeBloc.Rouge);
        jeu2.grille[2][1] = new Bloc(1, 2, TypeBloc.Bleu);
        jeu2.grille[2][1] = new Bloc(1, 2, TypeBloc.Bleu);

         */
 /*
        
        
        
        jeu2.grille[0][0] = new Bloc(0, 0, TypeBloc.Bleu);
        jeu2.grille[1][0] = new Bloc(0, 1, TypeBloc.Bleu);
        jeu2.grille[2][0] = new Bloc(0, 2, TypeBloc.Bleu);
        jeu2.grille[3][0] = new Bloc(0, 3, TypeBloc.Bleu);
        jeu2.grille[0][1] = new Bloc(1, 0, TypeBloc.Rouge);
        jeu2.grille[1][1] = new Bloc(1, 1, TypeBloc.Rouge);
        jeu2.grille[2][1] = new Bloc(1, 2, TypeBloc.Rouge);
        jeu2.grille[3][1] = new Bloc(1, 3, TypeBloc.Rouge);
         */
 /*
        
        Personnage perso = new Personnage() ;
        Lance lance = new Lance();
        Epee epee = new Epee() ;
        perso.getPieces().setSoldePiece(500);
        System.out.println(perso.getPieces().getSoldePiece());
        perso.getPieces().acheterArme(perso, lance);
        System.out.println(jeu2);
        
        
        lance.attaquer(jeu2.grille[3][1], jeu2);   
        lance.attaquer(jeu2.grille[3][1], jeu2);  
        lance.attaquer(jeu2.grille[3][1], jeu2);  
        lance.attaquer(jeu2.grille[3][1], jeu2);  
        lance.attaquer(jeu2.grille[3][1], jeu2); 
         */
 /*
        perso.getArmeEquipee().attaquer(jeu2.grille[3][1], jeu2);   
        perso.getArmeEquipee().attaquer(jeu2.grille[3][1], jeu2);  
        perso.getArmeEquipee().attaquer(jeu2.grille[3][1], jeu2);  
        perso.getArmeEquipee().attaquer(jeu2.grille[3][1], jeu2);  
        perso.getArmeEquipee().attaquer(jeu2.grille[3][1], jeu2); 
         */
 /*
        epee.attaquer(jeu2.grille[3][0], jeu2);   
        epee.attaquer(jeu2.grille[3][0], jeu2);  
        epee.attaquer(jeu2.grille[3][0], jeu2);  
        epee.attaquer(jeu2.grille[3][0], jeu2);  
        epee.attaquer(jeu2.grille[3][0], jeu2); */
        //System.out.println(jeu2);
        // test controle attaque epee
        /*
        Personnage personnage = new Personnage(0,2);
        EnvironnementJeu jeu = new EnvironnementJeu(4, 4, personnage);
        controleurPersonnage c = new controleurPersonnage(jeu);
        jeu.grille[3][0] = new Bloc(0, 3, TypeBloc.Bleu);
        /*
        jeu.grille[3][3] = new Bloc(3, 3, TypeBloc.Bleu);
        jeu.grille[3][2] = new Bloc(2, 3, TypeBloc.Bleu);
        jeu.grille[2][2] = new Bloc(2, 2, TypeBloc.Bleu);
        jeu.grille[1][2] = new Bloc(2, 1, TypeBloc.Bleu);
        
        
        jeu.grille[3][1] = new Bloc(1, 3, TypeBloc.Bleu);
        jeu.grille[2][1] = new Bloc(1, 2, TypeBloc.Bleu);
        System.out.println(jeu);
        FenetrePartie f = new FenetrePartie(c, "titre");
        
        while(!jeu.finPartie()){
            //System.out.println("test");
            jeu.grille[2][0] = new Bloc(0, 2, TypeBloc.Bleu);
        }
       
        System.out.println("fin");
        
        // test controle attaque lance
        /*
        Personnage personnage = new Personnage(0,2);
        EnvironnementJeu jeu = new EnvironnementJeu(4, 4, personnage);
        controleurPersonnage c = new controleurPersonnage(jeu);
        jeu.grille[3][0] = new Bloc(0, 3, TypeBloc.Bleu);
        jeu.grille[3][3] = new Bloc(3, 3, TypeBloc.Bleu);
        jeu.grille[3][2] = new Bloc(2, 3, TypeBloc.Bleu);
        jeu.grille[2][2] = new Bloc(2, 2, TypeBloc.Bleu);
        jeu.grille[1][2] = new Bloc(2, 1, TypeBloc.Bleu);
        
        
        jeu.grille[3][1] = new Bloc(1, 3, TypeBloc.Bleu);
        jeu.grille[2][1] = new Bloc(1, 2, TypeBloc.Bleu);
        System.out.println(jeu);
        FenetrePartie f = new FenetrePartie(c, "titre");
         */
        //test grappin
        /*
        Personnage personnage = new Personnage(0,2);
        EnvironnementJeu jeu = new EnvironnementJeu(7, 4, personnage);
        controleurPersonnage c = new controleurPersonnage(jeu);
        jeu.grille[3][0] = new Bloc(0, 3, TypeBloc.Bleu);
        jeu.grille[3][3] = new Bloc(3, 3, TypeBloc.Bleu);
        jeu.grille[3][2] = new Bloc(2, 3, TypeBloc.Bleu);
        jeu.grille[3][4] = new Bloc(4, 3, TypeBloc.Bleu);
        jeu.grille[3][5] = new Bloc(5, 3, TypeBloc.Bleu);
        jeu.grille[3][6] = new Bloc(6, 3, TypeBloc.Bleu);
        
        
        jeu.grille[2][5] = new Bloc(5, 2, TypeBloc.Bleu);
        jeu.grille[3][1] = new Bloc(1, 3, TypeBloc.Bleu);
        jeu.grille[0][5] = new Bloc(5, 0, TypeBloc.Rouge);
        jeu.grille[1][5] = new Bloc(5, 1, TypeBloc.Rouge);
        
        System.out.println(jeu);
        FenetrePartie f = new FenetrePartie(c, "titre");
         */
 /*
        //Test Bottes
        Personnage personnage = new Personnage(0,3);
        EnvironnementJeu jeu = new EnvironnementJeu(7, 5, personnage);
        controleurPersonnage c = new controleurPersonnage(jeu);
        jeu.grille[4][0] = new Bloc(0, 4, TypeBloc.Bleu);
        jeu.grille[4][3] = new Bloc(3, 4, TypeBloc.Bleu);
        jeu.grille[4][2] = new Bloc(2, 4, TypeBloc.Bleu);
        jeu.grille[4][4] = new Bloc(4, 4, TypeBloc.Bleu);
        jeu.grille[4][5] = new Bloc(5, 4, TypeBloc.Bleu);
        jeu.grille[4][6] = new Bloc(6, 4, TypeBloc.Bleu);
        
        
        jeu.grille[3][5] = new Bloc(5, 3, TypeBloc.Bleu);
        jeu.grille[4][1] = new Bloc(1, 4, TypeBloc.Bleu);
        jeu.grille[2][5] = new Bloc(5, 2, TypeBloc.Rouge);
        jeu.grille[3][4] = new Bloc(4, 3, TypeBloc.Rouge);
        jeu.grille[1][5] = new Bloc(5, 1, TypeBloc.Rouge);

        
        System.out.println(jeu);
        FenetrePartie f = new FenetrePartie(c, "titre");
         */
        //TEST 1: déblocage et achat d'un objet
        /*
        Joueur j = new Joueur();
        j.getGemmes().setSoldeGemme(5000);
        j.getPieces().setSoldePiece(5000);
        
        BoutiqueInGame big = new BoutiqueInGame(j);
        BoutiqueMenu bm = new BoutiqueMenu(j);
        bm.vendre(j, j.getObjetBloque("Arme", 0));
        big.vendre(j, j.getObjetDebloque("Arme", 0));
        System.out.println(j.getPersonnageJoueur().getArmeEquipee());
         */
        //TEST 2 : tentative de déblocage sans solde suffisant
        /*
        Joueur j = new Joueur();
        j.getGemmes().setSoldeGemme(0);
        j.getPieces().setSoldePiece(5000);
        
        BoutiqueMenu bm = new BoutiqueMenu(j);
        bm.vendre(j, j.getObjetBloque("Arme", 0));
         */
        //TEST 3: tentative d'achat sans solde de pièces suffisant
        /*
        Joueur j = new Joueur();
        j.getGemmes().setSoldeGemme(5000);
        j.getPieces().setSoldePiece(0);
        
        BoutiqueMenu bm = new BoutiqueMenu(j);
        BoutiqueInGame big = new BoutiqueInGame(j);
        bm.vendre(j, j.getObjetBloque("Arme", 0));
        big.vendre(j, j.getObjetDebloque("Arme", 0));
        System.out.println(j.getPersonnageJoueur().getArmeEquipee());
         */
        //TEST 4: génération de produits vendus dans la boutique du menu
        /*
        Joueur j = new Joueur();
        j.getGemmes().setSoldeGemme(5000);
        j.getPieces().setSoldePiece(5000);

        BoutiqueMenu bm = new BoutiqueMenu(j);
        bm.genererProduitsVendus();
        System.out.println(bm.getListesProduitsVendus());
        bm.vendre(j, bm.getListesProduitsVendus().get("Arme").get(0)); //ATETNTION: vu queles objets vendus sont générés aléatoirement, il est possible qu'aucuen arme ne soit présente
         */
        //TEST 5: génération de produits vendus dans la boutique ingame
        Joueur j = new Joueur();
        j.getGemmes().setSoldeGemme(5000);
        j.getPieces().setSoldePiece(5000);
        BoutiqueInGame big = new BoutiqueInGame(j);
        big.genererProduitsVendus();
        System.out.println(big.getListeProduitsVendus());
        big.vendre(j, big.getListeProduitsVendus().get(0));
        System.out.println(j.getPersonnageJoueur().getArmeEquipee());

        //Test Récompenses quotidienne
        /*
        Joueur daryl = new Joueur() ;
        System.out.println(daryl);
        System.out.println("\n\n");
        RecompensesQuotidienne rq = new RecompensesQuotidienne() ;
        rq.recupererRecompense(daryl);
        System.out.println(daryl);
        
         */
    }

}
