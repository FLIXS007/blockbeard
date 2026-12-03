package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) envoyé en fin de partie arcade pour enregistrer un score.
 *
 * <p>Circuit des données :
 * Jeu / interface web
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController#enregistrerScore}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService#enregistrerScore}.
 */
public record ScoreArcadeRequest(Long idJoueur, Long score) {
}
