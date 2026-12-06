package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) envoyé en fin de partie arcade pour enregistrer un score
 * et, si renseigné, créditer les gemmes gagnées (issues des pièces récoltées en partie).
 *
 * <p>Circuit des données :
 * Jeu / interface web
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController#enregistrerScore}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService#enregistrerScore}.
 *
 * <p>Le champ {@code gemmesGagnees} est facultatif ({@code null} équivaut à {@code 0}).
 */
public record ScoreArcadeRequest(Long idJoueur, Long score, Long gemmesGagnees) {
}
