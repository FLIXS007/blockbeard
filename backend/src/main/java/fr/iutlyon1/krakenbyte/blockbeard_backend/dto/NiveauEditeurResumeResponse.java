package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import java.time.LocalDate;

/**
 * Objet d'échange (données sortantes) résumant un niveau communautaire pour la liste d'accueil,
 * sans transporter tout le contenu de la grille afin de garder des réponses rapides.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeEditeur}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.CommunautaireController}
 * {@literal ->} interface web / jeu (galerie des niveaux communautaires).
 */
public record NiveauEditeurResumeResponse(
        Long idPartieModeEditeur,
        Long idCreateur,
        String nomCreateur,
        String titrePartie,
        LocalDate dateCreation,
        Long nbLike,
        Long tempsMoyen,
        Long nbReussites
) {
}
