package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * Entité JPA représentant un joueur dans la base de données Supabase (table {@code "Joueur"}).
 *
 * <p>Circuit des données :
 * Table {@code "Joueur"} (Supabase)
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService},
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.JoueurService},
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService} et
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}.
 *
 * <p>Remarque de sécurité : cette classe n'est jamais renvoyée directement au navigateur
 * afin de ne jamais exposer le mot de passe ni l'adresse électronique. Elle est toujours
 * convertie en {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.JoueurResponse}.
 */
@Entity
@Table(name = "\"Joueur\"")
public class Joueur {

    /** Clé primaire générée automatiquement par PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"idJoueur\"")
    private Long idJoueur;

    /** Pseudonyme unique du joueur (15 caractères maximum, obligatoire). */
    @Column(name = "\"nomJoueur\"", nullable = false, unique = true, length = 15)
    private String nomJoueur;

    /** Adresse électronique unique servant d'identifiant de connexion. */
    @Column(name = "\"mailJoueur\"", unique = true)
    private String mailJoueur;

    /** Solde de pièces du joueur (utilisé pour les achats en boutique). */
    @Column(name = "\"porteMonnaie\"")
    private Long porteMonnaie = 0L;

    /** Meilleur score obtenu par le joueur en mode arcade (utilisé pour le classement). */
    @Column(name = "\"recordArcade\"")
    private Long recordArcade = 0L;

    /** Identifiant technique hérité de l'ancienne authentification Supabase (facultatif). */
    @Column(name = "auth_user_id", unique = true)
    private UUID authUserId;

    /** Empreinte chiffrée du mot de passe (algorithme BCrypt, jamais stocké en clair). */
    @Column(name = "\"motDePasse\"")
    private String motDePasse;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public Joueur() {
    }

    /** Crée un nouveau joueur avec son pseudo et son adresse électronique (solde et record à 0). */
    public Joueur(String nomJoueur, String mailJoueur) {
        this.nomJoueur = nomJoueur;
        this.mailJoueur = mailJoueur;
    }

    public Long getIdJoueur() {
        return idJoueur;
    }

    public String getNomJoueur() {
        return nomJoueur;
    }

    public String getMailJoueur() {
        return mailJoueur;
    }

    public Long getPorteMonnaie() {
        return porteMonnaie;
    }

    public Long getRecordArcade() {
        return recordArcade;
    }

    public UUID getAuthUserId() {
        return authUserId;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setNomJoueur(String nomJoueur) {
        this.nomJoueur = nomJoueur;
    }

    public void setMailJoueur(String mailJoueur) {
        this.mailJoueur = mailJoueur;
    }

    public void setPorteMonnaie(Long porteMonnaie) {
        this.porteMonnaie = porteMonnaie;
    }

    public void setRecordArcade(Long recordArcade) {
        this.recordArcade = recordArcade;
    }

    public void setAuthUserId(UUID authUserId) {
        this.authUserId = authUserId;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
