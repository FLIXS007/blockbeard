package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

import java.time.OffsetDateTime;

/**
 * Objet d'échange (données sortantes) renvoyé de manière uniforme dès qu'une requête
 * échoue sur l'API (validation, ressource introuvable, conflit, etc.).
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.exception.GlobalExceptionHandler}
 * {@literal ->} réponse JSON lue par {@code connexion.js}, {@code inscription.js} ou le jeu
 * (via le champ {@code message}).
 */
public record ErreurApiResponse(int status, String message, OffsetDateTime timestamp) {
}
