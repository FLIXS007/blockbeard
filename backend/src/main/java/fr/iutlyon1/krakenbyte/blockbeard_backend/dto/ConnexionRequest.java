package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) transportant les identifiants de connexion en JSON.
 *
 * <p>Circuit des données :
 * {@code pageconnexion.html} ({@code src/ui/connexion.js})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.AuthController#connexion}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService#connexion}.
 */
public record ConnexionRequest(String email, String password) {
}
