package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données sortantes) représentant un objet possédé par un joueur,
 * avec son état ({@code estEquipe}).
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Possede} (relié à {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Equipement})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.BoutiqueController}
 * {@literal ->} interface web / jeu (affichage de l'inventaire ou confirmation d'achat/équipement).
 */
public record InventaireItemResponse(
        Long idEquipement,
        String nomEquipement,
        String typeEquipement,
        String descriptionEquipement,
        Boolean estEquipe
) {
}
