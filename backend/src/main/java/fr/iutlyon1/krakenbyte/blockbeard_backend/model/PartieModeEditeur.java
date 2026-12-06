package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * Entité JPA représentant un niveau créé par un joueur pour le mode communautaire
 * (table {@code "PartieModeEditeur"} sur Supabase).
 *
 * <p>Circuit des données :
 * Table {@code "PartieModeEditeur"} (Supabase)
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeEditeurRepository}
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResumeResponse}
 * ou {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResponse}.
 */
@Entity
@Table(name = "\"PartieModeEditeur\"")
public class PartieModeEditeur {

    private static final ZoneId FUSEAU_PARIS = ZoneId.of("Europe/Paris");

    /** Clé primaire générée automatiquement par PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"idPartieModeEditeur\"")
    private Long idPartieModeEditeur;

    /** Joueur ayant créé et publié le niveau (clé étrangère {@code "idCreateur"}). */
    @ManyToOne
    @JoinColumn(name = "\"idCreateur\"", nullable = false)
    private Joueur createur;

    /** Titre affiché du niveau communautaire. */
    @Column(name = "\"titrePartie\"", nullable = false)
    private String titrePartie;

    /** Date de publication du niveau (colonne SQL {@code date}). */
    @Column(name = "\"dateCreation\"", nullable = false)
    private LocalDate dateCreation;

    /** Nombre total de mentions « j'aime » reçues par le niveau. */
    @Column(name = "\"nbLike\"")
    private Long nbLike = 0L;

    /** Temps moyen de réussite en secondes (recalculé à chaque nouvelle victoire). */
    @Column(name = "\"tempsMoyen\"")
    private Long tempsMoyen = 0L;

    /** Nombre total de joueurs ayant terminé ce niveau (sert au calcul de {@code tempsMoyen}). */
    @Column(name = "\"nbReussites\"")
    private Long nbReussites = 0L;

    /**
     * Structure complète du niveau (grille, blocs, pièges, position de départ, etc.)
     * stockée au format {@code jsonb} dans PostgreSQL.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "\"contenuNiveau\"", columnDefinition = "jsonb")
    private String contenuNiveau;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public PartieModeEditeur() {
    }

    /** Crée un nouveau niveau communautaire initialisé à la date du jour (heure de Paris) avec 0 réussite et 0 mention « j'aime ». */
    public PartieModeEditeur(Joueur createur, String titrePartie, String contenuNiveau) {
        this.createur = createur;
        this.titrePartie = titrePartie;
        this.contenuNiveau = contenuNiveau;
        this.dateCreation = LocalDate.now(FUSEAU_PARIS);
        this.nbLike = 0L;
        this.tempsMoyen = 0L;
        this.nbReussites = 0L;
    }

    public Long getIdPartieModeEditeur() {
        return idPartieModeEditeur;
    }

    public Joueur getCreateur() {
        return createur;
    }

    public void setCreateur(Joueur createur) {
        this.createur = createur;
    }

    public String getTitrePartie() {
        return titrePartie;
    }

    public void setTitrePartie(String titrePartie) {
        this.titrePartie = titrePartie;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Long getNbLike() {
        return nbLike;
    }

    public void setNbLike(Long nbLike) {
        this.nbLike = nbLike;
    }

    public Long getTempsMoyen() {
        return tempsMoyen;
    }

    public void setTempsMoyen(Long tempsMoyen) {
        this.tempsMoyen = tempsMoyen;
    }

    public Long getNbReussites() {
        return nbReussites;
    }

    public void setNbReussites(Long nbReussites) {
        this.nbReussites = nbReussites;
    }

    public String getContenuNiveau() {
        return contenuNiveau;
    }

    public void setContenuNiveau(String contenuNiveau) {
        this.contenuNiveau = contenuNiveau;
    }
}
