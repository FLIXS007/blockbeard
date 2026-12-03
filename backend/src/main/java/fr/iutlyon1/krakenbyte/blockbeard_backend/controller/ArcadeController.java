package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ClassementResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.PartieArcadeResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ScoreArcadeRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur HTTP exposant les routes du mode arcade ({@code /api/arcade/...}).
 *
 * <p>Circuit des données :
 * Cœur du jeu / interface web
 * {@literal ->} {@code ArcadeController}
 * {@literal ->} {@link ArcadeService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeArcadeRepository}
 * et {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} tables {@code "PartieModeArcade"}, {@code "A_joue"} et {@code "Joueur"} (Supabase).
 */
@RestController
@RequestMapping("/api/arcade")
@CrossOrigin(origins = "*")
public class ArcadeController {

    private final ArcadeService arcadeService;

    public ArcadeController(ArcadeService arcadeService) {
        this.arcadeService = arcadeService;
    }

    /**
     * Route {@code POST /api/arcade/score} : enregistre le score d'une partie terminée
     * et met à jour le meilleur score du joueur si nécessaire (renvoie HTTP 201).
     */
    @PostMapping("/score")
    @ResponseStatus(HttpStatus.CREATED)
    public PartieArcadeResponse enregistrerScore(@RequestBody ScoreArcadeRequest request) {
        return arcadeService.enregistrerScore(request);
    }

    /** Route {@code GET /api/arcade/classement} : renvoie le classement des 10 meilleurs joueurs. */
    @GetMapping("/classement")
    public List<ClassementResponse> getClassementTop10() {
        return arcadeService.getClassementTop10();
    }

    /** Route {@code GET /api/arcade/historique/{idJoueur}} : renvoie les parties d'un joueur par date décroissante. */
    @GetMapping("/historique/{idJoueur}")
    public List<PartieArcadeResponse> getHistoriqueJoueur(@PathVariable Long idJoueur) {
        return arcadeService.getHistoriqueJoueur(idJoueur);
    }
}
