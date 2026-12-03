package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.RecompenseQuotidienneRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.RecompenseQuotidienneResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.RecompenseQuotidienneService;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur HTTP exposant les routes des récompenses quotidiennes ({@code /api/recompenses/...}).
 *
 * <p>Circuit des données :
 * {@code accueil.html} ({@code src/ui/accueil.js}, bouton {@code #bouton-Calendrier})
 * {@literal ->} {@code RecompenseQuotidienneController}
 * {@literal ->} {@link RecompenseQuotidienneService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.RecompenseQuotidienneRepository}
 * et {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} tables {@code "RecompensesQuotidiennes"} et {@code "Joueur"} (Supabase).
 */
@RestController
@RequestMapping("/api/recompenses")
@CrossOrigin(origins = "*")
public class RecompenseQuotidienneController {

    private final RecompenseQuotidienneService recompenseQuotidienneService;

    public RecompenseQuotidienneController(RecompenseQuotidienneService recompenseQuotidienneService) {
        this.recompenseQuotidienneService = recompenseQuotidienneService;
    }

    /**
     * Route {@code GET /api/recompenses/{idJoueur}} : consulte la progression sur 7 jours
     * et indique si la récompense du jour est disponible.
     */
    @GetMapping("/{idJoueur}")
    public RecompenseQuotidienneResponse consulterEtat(@PathVariable Long idJoueur) {
        return recompenseQuotidienneService.consulterEtat(idJoueur);
    }

    /**
     * Route {@code POST /api/recompenses/reclamer} : attribue la récompense du jour au joueur,
     * met à jour son porte-monnaie et enregistre la date de récupération.
     */
    @PostMapping("/reclamer")
    public RecompenseQuotidienneResponse reclamerRecompense(@RequestBody RecompenseQuotidienneRequest request) {
        return recompenseQuotidienneService.reclamerRecompense(request);
    }
}
