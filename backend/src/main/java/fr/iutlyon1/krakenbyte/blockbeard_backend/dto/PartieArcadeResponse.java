package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import java.time.OffsetDateTime;

/**
 * Objet d'échange (données sortantes) résumant une partie arcade enregistrée.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeArcade}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController}
 * {@literal ->} interface web / jeu (confirmation d'enregistrement ou affichage de l'historique).
 */
public record PartieArcadeResponse(Long idPartieModeArcade, Long score, OffsetDateTime datePartie) {
}
