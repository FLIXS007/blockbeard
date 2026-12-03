package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données sortantes) décrivant un article disponible dans le catalogue de la boutique.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Equipement}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService#getCatalogue}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.BoutiqueController#getCatalogue}
 * {@literal ->} interface web / jeu (affichage du catalogue).
 */
public record EquipementResponse(
        Long idEquipement,
        String typeEquipement,
        Long prixEquipementPiece,
        Long prixEquipementGemmes,
        String nomEquipement,
        String descriptionEquipement
) {
}
