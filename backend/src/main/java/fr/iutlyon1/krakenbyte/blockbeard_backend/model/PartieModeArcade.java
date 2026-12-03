package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité JPA représentant une partie jouée en mode arcade (table {@code "PartieModeArcade"}).
 *
 * <p>Circuit des données :
 * Fin de partie dans le jeu
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeArcadeRepository}
 * {@literal ->} tables {@code "PartieModeArcade"} et {@code "A_joue"} (Supabase).
 */
@Entity
@Table(name = "\"PartieModeArcade\"")
public class PartieModeArcade {

    /** Clé primaire générée automatiquement par PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"idPartieModeArcade\"")
    private Long idPartieModeArcade;

    /** Score final obtenu lors de la partie (toujours positif ou nul). */
    @Column(name = "\"score\"", nullable = false)
    private Long score;

    /** Date et heure exactes de la fin de partie (avec fuseau horaire). */
    @Column(name = "\"datePartie\"")
    private OffsetDateTime datePartie;

    /**
     * Liaison plusieurs-à-plusieurs avec les joueurs via la table d'association {@code "A_joue"}.
     * L'ajout d'un joueur dans cette liste enregistre automatiquement le lien dans {@code "A_joue"}.
     */
    @ManyToMany
    @JoinTable(
            name = "\"A_joue\"",
            joinColumns = @JoinColumn(name = "\"idPartieArcade\""),
            inverseJoinColumns = @JoinColumn(name = "\"idJoueur\"")
    )
    private List<Joueur> joueurs = new ArrayList<>();

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public PartieModeArcade() {
    }

    /** Crée une nouvelle partie avec son score et enregistre automatiquement la date actuelle. */
    public PartieModeArcade(Long score) {
        this.score = score;
        this.datePartie = OffsetDateTime.now();
    }

    public Long getIdPartieModeArcade() {
        return idPartieModeArcade;
    }

    public Long getScore() {
        return score;
    }

    public void setScore(Long score) {
        this.score = score;
    }

    public OffsetDateTime getDatePartie() {
        return datePartie;
    }

    public void setDatePartie(OffsetDateTime datePartie) {
        this.datePartie = datePartie;
    }

    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    public void setJoueurs(List<Joueur> joueurs) {
        this.joueurs = joueurs;
    }
}
