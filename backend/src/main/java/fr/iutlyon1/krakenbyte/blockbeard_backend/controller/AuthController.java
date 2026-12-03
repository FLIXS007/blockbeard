package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ConnexionRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InscriptionRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.JoueurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur HTTP exposant les routes d'authentification ({@code /api/auth/...}).
 *
 * <p>Circuit des données :
 * {@code inscription.html} ({@code src/ui/inscription.js}) ou {@code pageconnexion.html} ({@code src/ui/connexion.js})
 * {@literal ->} {@code AuthController} (reçoit le JSON et délègue sans contenir de logique métier)
 * {@literal ->} {@link AuthService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} table {@code "Joueur"} (Supabase)
 * {@literal ->} renvoie un {@link JoueurResponse} au format JSON.
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Route {@code POST /api/auth/inscription} (appelée par {@code src/ui/inscription.js}).
     * Renvoie le code HTTP 201 (Créé) avec le profil public du joueur créé.
     */
    @PostMapping("/inscription")
    @ResponseStatus(HttpStatus.CREATED)
    public JoueurResponse inscription(@RequestBody InscriptionRequest request) {
        return authService.inscription(request);
    }

    /**
     * Route {@code POST /api/auth/connexion} (appelée par {@code src/ui/connexion.js}).
     * Renvoie le code HTTP 200 avec le profil public du joueur connecté, ou 401 si les identifiants sont faux.
     */
    @PostMapping("/connexion")
    public JoueurResponse connexion(@RequestBody ConnexionRequest request) {
        return authService.connexion(request);
    }
}
