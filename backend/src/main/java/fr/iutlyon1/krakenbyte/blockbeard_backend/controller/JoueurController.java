package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.JoueurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.JoueurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur HTTP exposant la consultation des profils publics de joueurs ({@code /api/joueurs}).
 *
 * <p>Circuit des données :
 * Interface web / jeu
 * {@literal ->} {@code JoueurController}
 * {@literal ->} {@link JoueurService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} table {@code "Joueur"} (Supabase)
 * {@literal ->} renvoie un ou plusieurs {@link JoueurResponse} en JSON.
 */
@RestController
@RequestMapping("/api/joueurs")
@CrossOrigin(origins = "*")
public class JoueurController {

    private final JoueurService joueurService;

    public JoueurController(JoueurService joueurService) {
        this.joueurService = joueurService;
    }

    /** Route {@code GET /api/joueurs} : renvoie la liste publique de tous les joueurs. */
    @GetMapping
    public List<JoueurResponse> getAllJoueurs() {
        return joueurService.getAllJoueurs();
    }

    /** Route {@code GET /api/joueurs/{id}} : renvoie le profil public d'un joueur précis (ou erreur 404). */
    @GetMapping("/{id}")
    public JoueurResponse getJoueurById(@PathVariable Long id) {
        return joueurService.getJoueurById(id);
    }
}
