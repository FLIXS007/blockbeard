package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entité JPA représentant le suivi des récompenses quotidiennes d'un joueur
 * (table {@code "RecompensesQuotidiennes"} sur Supabase).
 *
 * <p>Circuit des données :
 * Table {@code "RecompensesQuotidiennes"} (Supabase)
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.RecompenseQuotidienneRepository}
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.RecompenseQuotidienneService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.RecompenseQuotidienneResponse}.
 *
 * <p>Particularité du schéma Supabase :
 * la colonne {@code "jourActuel"} est de type {@code timestamp without time zone} ({@link LocalDateTime}),
 * donc le service y encode le numéro du jour (1 à 7) dans le jour du mois de la date fixe
 * {@code 2000-01-01} à {@code 2000-01-07}.
 */
@Entity
@Table(name = "\"RecompensesQuotidiennes\"")
public class RecompenseQuotidienne {

    /** Clé primaire générée automatiquement par PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"idRecompense\"")
    private Long idRecompense;

    /** Joueur concerné (relation un-à-un via la colonne unique {@code "idJoueur"} de la table Supabase). */
    @OneToOne
    @JoinColumn(name = "\"idJoueur\"", nullable = false, unique = true)
    private Joueur joueur;

    /**
     * Date technique stockant le dernier jour réclamé dans le cycle de 7 jours
     * (exemple : {@code 2000-01-03 00:00:00} pour le jour 3).
     */
    @Column(name = "\"jourActuel\"")
    private LocalDateTime jourActuel;

    /** Date et heure exactes de la dernière récupération effectuée par le joueur. */
    @Column(name = "\"derniereRecuperation\"")
    private LocalDateTime derniereRecuperation;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public RecompenseQuotidienne() {
    }

    public RecompenseQuotidienne(Joueur joueur, LocalDateTime jourActuel, LocalDateTime derniereRecuperation) {
        this.joueur = joueur;
        this.jourActuel = jourActuel;
        this.derniereRecuperation = derniereRecuperation;
    }

    public Long getIdRecompense() {
        return idRecompense;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public LocalDateTime getJourActuel() {
        return jourActuel;
    }

    public void setJourActuel(LocalDateTime jourActuel) {
        this.jourActuel = jourActuel;
    }

    public LocalDateTime getDerniereRecuperation() {
        return derniereRecuperation;
    }

    public void setDerniereRecuperation(LocalDateTime derniereRecuperation) {
        this.derniereRecuperation = derniereRecuperation;
    }
}
