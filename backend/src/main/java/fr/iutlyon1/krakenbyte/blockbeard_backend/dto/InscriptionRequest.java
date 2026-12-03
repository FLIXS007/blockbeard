package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) transportant le formulaire d'inscription en JSON.
 *
 * <p>Circuit des données :
 * {@code inscription.html} ({@code src/ui/inscription.js})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.AuthController#inscription}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService#inscription}.
 */
public record InscriptionRequest(String pseudo, String email, String password) {
}
