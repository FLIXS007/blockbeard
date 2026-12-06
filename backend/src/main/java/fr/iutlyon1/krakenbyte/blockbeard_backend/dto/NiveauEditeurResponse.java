package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import tools.jackson.databind.JsonNode;

import java.time.LocalDate;

/**
 * Objet d'échange (données sortantes) contenant toutes les informations d'un niveau communautaire,
 * y compris sa structure complète ({@code contenuNiveau}) pour le charger et y jouer.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeEditeur}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.CommunautaireController}
 * {@literal ->} interface web / jeu (lancement du niveau).
 */
public record NiveauEditeurResponse(
        Long idPartieModeEditeur,
        Long idCreateur,
        String nomCreateur,
        String titrePartie,
        LocalDate dateCreation,
        Long nbLike,
        Long tempsMoyen,
        Long nbReussites,
        JsonNode contenuNiveau
) {
}
