package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import tools.jackson.databind.JsonNode;

/**
 * Objet d'échange (données entrantes) envoyé lors de la publication d'un niveau communautaire.
 *
 * <p>Circuit des données :
 * Éditeur de niveaux (interface web / jeu)
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.CommunautaireController#publierNiveau}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService#publierNiveau}.
 */
public record CreationNiveauRequest(
        Long idCreateur,
        String titrePartie,
        JsonNode contenuNiveau
) {
}
