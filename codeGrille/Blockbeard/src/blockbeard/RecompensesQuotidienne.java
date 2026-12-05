/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blockbeard;

import static java.time.DayOfWeek.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * Cette classe représente les récompenses quotidiennes que le joueur pourra
 * réclamer chaque jour
 *
 * @author ddjol
 */
public class RecompensesQuotidienne {

    int[] gemmesParJour = {15, 20, 25, 50, 100, 150};

    public void recupererRecompense(Joueur j) {
        //On vérifie qu'une journée s'est bien écoulée
        //J'ai mis la condition en commentaire pour les tests PENSER A LE REMETTRE !!!!!
        if ( /*LocalDateTime.now().minusDays(1).isAfter(j.getDerniereConnexion())*/1 == 1) {
            switch (LocalDateTime.now().getDayOfWeek()) {
                case MONDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[0]);
                    break;

                case TUESDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[1]);
                    break;

                case WEDNESDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[2]);
                    break;

                case THURSDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[3]);
                    break;

                case FRIDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[4]);
                    break;

                case SATURDAY:
                    j.getGemmes().ajouterGemmes(this.gemmesParJour[5]);
                    break;

                // Fonctionne mais il n'y a pas encore de cosmétique dans le jeu      
                case SUNDAY:
                    if (!j.getListesObjetsBloques().isEmpty()) {

                        int type_objet = (int) (Math.random() * 3) + 1;
                        if (type_objet == 1) {
                            j.reclamerObjet("Arme", j.getObjetBloque("Arme", (int) (Math.random() * j.getNbObjetsTypeBloquees("Arme")) ));
                        }
                        if (type_objet == 2) {
                            j.reclamerObjet("Gadget", j.getObjetBloque("Gadget", (int) (Math.random() * j.getNbObjetsTypeBloquees("Gadget")) ));
                        }
                        if (type_objet == 3) {
                            j.reclamerObjet("Cosmétique", j.getObjetBloque("Cosmétique", (int) (Math.random() * j.getNbObjetsTypeBloquees("Cosmétique")) ));
                        }
                    }

                    break;

            }
        }

    }

}
