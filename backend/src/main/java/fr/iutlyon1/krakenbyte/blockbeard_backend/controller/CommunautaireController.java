package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.CreationNiveauRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResumeResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ReussiteNiveauRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur HTTP exposant les routes du mode communautaire et éditeur de niveaux
 * ({@code /api/communautaire/...}).
 *
 * <p>Circuit des données :
 * Page {@code communautaire.html} / éditeur de niveaux
 * {@literal ->} {@code CommunautaireController}
 * {@literal ->} {@link CommunautaireService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeEditeurRepository}
 * et {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} tables {@code "PartieModeEditeur"} et {@code "Joueur"} (Supabase).
 */
@RestController
@RequestMapping("/api/communautaire")
@CrossOrigin(origins = "*")
public class CommunautaireController {

    private final CommunautaireService communautaireService;

    public CommunautaireController(CommunautaireService communautaireService) {
        this.communautaireService = communautaireService;
    }

    /**
     * Route {@code GET /api/communautaire/niveaux} : renvoie la liste résumée des niveaux.
     * Paramètres facultatifs : {@code ?tri=likes} (par popularité) ou {@code ?recherche=...} (par titre).
     */
    @GetMapping("/niveaux")
    public List<NiveauEditeurResumeResponse> listerNiveaux(
            @RequestParam(required = false) String tri,
            @RequestParam(required = false) String recherche
    ) {
        return communautaireService.listerNiveaux(tri, recherche);
    }

    /** Route {@code GET /api/communautaire/niveaux/joueur/{idJoueur}} : renvoie les niveaux publiés par un joueur. */
    @GetMapping("/niveaux/joueur/{idJoueur}")
    public List<NiveauEditeurResumeResponse> listerNiveauxJoueur(@PathVariable Long idJoueur) {
        return communautaireService.listerNiveauxJoueur(idJoueur);
    }

    /** Route {@code GET /api/communautaire/niveaux/{idNiveau}} : charge le niveau complet (avec sa grille JSON). */
    @GetMapping("/niveaux/{idNiveau}")
    public NiveauEditeurResponse getNiveauParId(@PathVariable Long idNiveau) {
        return communautaireService.getNiveauParId(idNiveau);
    }

    /** Route {@code POST /api/communautaire/niveaux} : publie un nouveau niveau communautaire (renvoie HTTP 201). */
    @PostMapping("/niveaux")
    @ResponseStatus(HttpStatus.CREATED)
    public NiveauEditeurResponse publierNiveau(@RequestBody CreationNiveauRequest request) {
        return communautaireService.publierNiveau(request);
    }

    /** Route {@code POST /api/communautaire/niveaux/{idNiveau}/like} : ajoute une mention « j'aime » au niveau. */
    @PostMapping("/niveaux/{idNiveau}/like")
    public NiveauEditeurResumeResponse aimerNiveau(@PathVariable Long idNiveau) {
        return communautaireService.aimerNiveau(idNiveau);
    }

    /**
     * Route {@code POST /api/communautaire/niveaux/{idNiveau}/reussite} :
     * enregistre une victoire et met à jour le temps moyen de réussite.
     */
    @PostMapping("/niveaux/{idNiveau}/reussite")
    public NiveauEditeurResumeResponse enregistrerReussite(
            @PathVariable Long idNiveau,
            @RequestBody ReussiteNiveauRequest request
    ) {
        return communautaireService.enregistrerReussite(idNiveau, request);
    }

    /**
     * Route {@code DELETE /api/communautaire/niveaux/{idNiveau}?idJoueur=...} :
     * supprime un niveau (autorisé uniquement pour son créateur, renvoie HTTP 204).
     */
    @DeleteMapping("/niveaux/{idNiveau}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerNiveau(@PathVariable Long idNiveau, @RequestParam Long idJoueur) {
        communautaireService.supprimerNiveau(idNiveau, idJoueur);
    }
}
