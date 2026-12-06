package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ConnexionRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InscriptionRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.JoueurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Service métier gérant l'inscription et la connexion des joueurs.
 *
 * <p>Circuit des données :
 * {@code inscription.html} / {@code pageconnexion.html} ({@code inscription.js} / {@code connexion.js})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.AuthController}
 * {@literal ->} {@code AuthService} (validations + chiffrement BCrypt)
 * {@literal ->} {@link JoueurRepository}
 * {@literal ->} table {@code "Joueur"} (Supabase)
 * {@literal ->} retour en {@link JoueurResponse} (sans le mot de passe ni l'adresse électronique).
 */
@Service
public class AuthService {

    /** Expression simple garantissant une adresse de la forme {@code nom@domaine.extension}. */
    private static final String FORMAT_EMAIL = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";
    private static final int LONGUEUR_MAX_MOT_DE_PASSE = 72;

    private final JoueurRepository joueurRepository;
    // Composant de chiffrement irréversible BCrypt injecté depuis WebConfig
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(JoueurRepository joueurRepository, BCryptPasswordEncoder passwordEncoder) {
        this.joueurRepository = joueurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /** Convertit une entité {@link Joueur} en réponse publique sans données sensibles. */
    private JoueurResponse toResponse(Joueur joueur) {
        return new JoueurResponse(
                joueur.getIdJoueur(),
                joueur.getNomJoueur(),
                joueur.getPorteMonnaie(),
                joueur.getRecordArcade()
        );
    }

    /**
     * Inscrit un nouveau joueur après avoir vérifié la validité des champs et leur unicité,
     * puis chiffre le mot de passe avant l'enregistrement sur Supabase.
     */
    public JoueurResponse inscription(InscriptionRequest request) {
        // 1. Vérification que la requête et les trois champs obligatoires sont bien présents
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Les données d'inscription sont obligatoires.");
        }
        if (request.pseudo() == null || request.pseudo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le pseudo est obligatoire.");
        }
        if (request.email() == null || request.email().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'adresse e-mail est obligatoire.");
        }
        if (request.password() == null || request.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le mot de passe est obligatoire.");
        }

        // 2. Nettoyage des saisies (suppression des espaces inutiles et mise en minuscules de l'adresse)
        String pseudo = request.pseudo().trim();
        String email = request.email().trim().toLowerCase();

        // 3. Vérification des règles de format (en accord avec les contraintes de la base Supabase et BCrypt)
        if (pseudo.length() > 15) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le pseudo ne doit pas dépasser 15 caractères.");
        }
        if (!email.matches(FORMAT_EMAIL)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'adresse e-mail n'est pas valide.");
        }
        if (request.password().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le mot de passe doit contenir au moins 6 caractères.");
        }
        if (request.password().length() > LONGUEUR_MAX_MOT_DE_PASSE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le mot de passe ne doit pas dépasser 72 caractères.");
        }

        // 4. Vérification de l'unicité du pseudo et de l'adresse électronique en base
        if (joueurRepository.existsByNomJoueur(pseudo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce pseudo est déjà utilisé.");
        }
        if (joueurRepository.existsByMailJoueur(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette adresse e-mail est déjà utilisée.");
        }

        // 5. Création du joueur, chiffrement du mot de passe puis insertion dans la table "Joueur"
        Joueur joueur = new Joueur(pseudo, email);
        joueur.setMotDePasse(passwordEncoder.encode(request.password()));

        Joueur sauvegarde = joueurRepository.save(joueur);
        return toResponse(sauvegarde);
    }

    /**
     * Vérifie les identifiants d'un joueur existant et renvoie son profil public s'ils correspondent.
     */
    public JoueurResponse connexion(ConnexionRequest request) {
        // 1. Rejet immédiat si la requête est vide ou incomplète (même message flou par sécurité)
        if (request == null || request.email() == null || request.email().isBlank()
                || request.password() == null || request.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect.");
        }

        // 2. Recherche du joueur en base à partir de son adresse normalisée
        String email = request.email().trim().toLowerCase();

        Joueur joueur = joueurRepository.findByMailJoueur(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect."
                ));

        // 3. Comparaison du mot de passe saisi avec l'empreinte chiffrée enregistrée sur Supabase
        if (joueur.getMotDePasse() == null || !passwordEncoder.matches(request.password(), joueur.getMotDePasse())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect.");
        }

        return toResponse(joueur);
    }
}
