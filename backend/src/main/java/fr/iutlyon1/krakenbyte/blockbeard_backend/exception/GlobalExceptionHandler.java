package fr.iutlyon1.krakenbyte.blockbeard_backend.exception;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ErreurApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

/**
 * Gestionnaire centralisé des erreurs de l'API REST.
 *
 * <p>Circuit des données :
 * N'importe quel contrôleur ou service qui lève une exception
 * {@literal ->} {@code GlobalExceptionHandler}
 * {@literal ->} renvoie toujours un objet {@link ErreurApiResponse} propre en français
 * (sans jamais exposer de détails internes SQL ou techniques au navigateur).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Construit une réponse JSON homogène avec le code HTTP et le message lisible. */
    private ResponseEntity<ErreurApiResponse> construireReponse(int codeStatut, String message) {
        ErreurApiResponse corps = new ErreurApiResponse(codeStatut, message, OffsetDateTime.now());
        return ResponseEntity.status(codeStatut).body(corps);
    }

    /** Intercepte toutes les erreurs métier levées volontairement dans les services. */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErreurApiResponse> gererResponseStatus(ResponseStatusException ex) {
        String message = ex.getReason() != null ? ex.getReason() : "Erreur lors du traitement de la requête.";
        return construireReponse(ex.getStatusCode().value(), message);
    }

    /** Intercepte un corps JSON absent ou mal formé envoyé par un client. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErreurApiResponse> gererJsonInvalide(HttpMessageNotReadableException ex) {
        return construireReponse(
                HttpStatus.BAD_REQUEST.value(),
                "Le format des données JSON envoyées est invalide."
        );
    }

    /** Intercepte un paramètre d'URL de mauvais type (exemple : texte à la place d'un identifiant numérique). */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErreurApiResponse> gererTypeParametreInvalide(MethodArgumentTypeMismatchException ex) {
        return construireReponse(
                HttpStatus.BAD_REQUEST.value(),
                "Paramètre invalide dans l'adresse de la requête : " + ex.getName() + "."
        );
    }

    /** Intercepte un paramètre obligatoire manquant dans l'adresse (exemple : {@code ?idJoueur=...}). */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErreurApiResponse> gererParametreManquant(MissingServletRequestParameterException ex) {
        return construireReponse(
                HttpStatus.BAD_REQUEST.value(),
                "Le paramètre obligatoire '" + ex.getParameterName() + "' est manquant."
        );
    }

    /**
     * Intercepte une violation de contrainte en base de données (ex. doublon simultané
     * ou valeur interdite) pour renvoyer un conflit 409 propre au lieu d'une erreur 500 brute.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErreurApiResponse> gererConflitBaseDeDonnees(DataIntegrityViolationException ex) {
        return construireReponse(
                HttpStatus.CONFLICT.value(),
                "Conflit avec les données existantes ou contrainte de base de données non respectée."
        );
    }
}
