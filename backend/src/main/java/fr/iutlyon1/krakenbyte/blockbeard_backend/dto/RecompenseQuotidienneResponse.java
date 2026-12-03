package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Objet d'échange (données sortantes) décrivant l'état du calendrier de récompenses
 * quotidiennes d'un joueur et le résultat d'une éventuelle réclamation.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.RecompenseQuotidienne} +
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.RecompenseQuotidienneService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.RecompenseQuotidienneController}
 * {@literal ->} {@code accueil.html} ({@code src/ui/accueil.js}).
 */
public record RecompenseQuotidienneResponse(
        Long idJoueur,
        int jourActuel,
        long montantProchaineRecompense,
        boolean peutRecuperer,
        long porteMonnaie,
        long montantGagne,
        LocalDateTime derniereRecuperation,
        List<Long> baremeJours,
        String message
) {
}
