package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données sortantes) contenant uniquement les informations publiques d'un joueur.
 * Le mot de passe et l'adresse électronique sont volontairement exclus.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService} /
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.JoueurService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.AuthController} /
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.JoueurController}
 * {@literal ->} navigateur (stocké dans {@code localStorage} sous la clé {@code joueurConnecte}).
 */
public record JoueurResponse(Long idJoueur, String nomJoueur, Long porteMonnaie, Long recordArcade) {
}
