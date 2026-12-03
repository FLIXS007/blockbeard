package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) identifiant un joueur et un équipement
 * pour une action en boutique (achat ou équipement d'un objet).
 *
 * <p>Circuit des données :
 * Jeu / interface web
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.BoutiqueController}
 * ({@code acheterEquipement} ou {@code equiperObjet})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}.
 */
public record ActionEquipementRequest(Long idJoueur, Long idEquipement) {
}
