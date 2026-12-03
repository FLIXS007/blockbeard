package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) envoyé lorsque le joueur clique sur le bouton
 * de récupération de sa récompense quotidienne.
 *
 * <p>Circuit des données :
 * {@code accueil.html} ({@code src/ui/accueil.js})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.RecompenseQuotidienneController#reclamerRecompense}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.RecompenseQuotidienneService#reclamerRecompense}.
 */
public record RecompenseQuotidienneRequest(Long idJoueur) {
}
