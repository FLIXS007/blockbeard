package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;

/**
 * Entité JPA représentant un objet dans l'inventaire d'un joueur (table {@code "Possède"}).
 *
 * <p>Circuit des données :
 * Table {@code "Possède"} (Supabase)
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PossedeRepository}
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InventaireItemResponse}.
 *
 * <p>Contrairement à {@code "A_joue"}, cette table possède une colonne supplémentaire
 * ({@code "estEquipe"}), ce qui impose d'en faire une entité JPA à part entière avec une
 * clé composée ({@link PossedeId}).
 */
@Entity
@Table(name = "\"Possède\"")
public class Possede {

    /** Clé primaire composée formée de {@code idPossesseur} et {@code idEquipement}. */
    @EmbeddedId
    private PossedeId id;

    /** Joueur qui possède l'objet ({@code @MapsId} relie cette association à la clé composée). */
    @ManyToOne
    @MapsId("idPossesseur")
    @JoinColumn(name = "\"idPossesseur\"")
    private Joueur joueur;

    /** Équipement possédé ({@code @MapsId} relie cette association à la clé composée). */
    @ManyToOne
    @MapsId("idEquipement")
    @JoinColumn(name = "\"idEquipement\"")
    private Equipement equipement;

    /** Indique si l'objet est actuellement porté par le joueur ({@code true}) ou rangé ({@code false}). */
    @Column(name = "\"estEquipe\"")
    private Boolean estEquipe = false;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public Possede() {
    }

    /** Associe un équipement à un joueur et construit automatiquement la clé composée. */
    public Possede(Joueur joueur, Equipement equipement, Boolean estEquipe) {
        this.id = new PossedeId(joueur.getIdJoueur(), equipement.getIdEquipement());
        this.joueur = joueur;
        this.equipement = equipement;
        this.estEquipe = estEquipe;
    }

    public PossedeId getId() {
        return id;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    public Boolean getEstEquipe() {
        return estEquipe;
    }

    public void setEstEquipe(Boolean estEquipe) {
        this.estEquipe = estEquipe;
    }
}
