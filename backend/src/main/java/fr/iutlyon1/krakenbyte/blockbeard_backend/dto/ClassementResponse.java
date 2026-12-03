package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données sortantes) représentant une ligne du classement des 10 meilleurs joueurs.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService#getClassementTop10}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController#getClassementTop10}
 * {@literal ->} interface web / jeu (tableau des meilleurs scores).
 */
public record ClassementResponse(String nomJoueur, Long recordArcade) {
}
