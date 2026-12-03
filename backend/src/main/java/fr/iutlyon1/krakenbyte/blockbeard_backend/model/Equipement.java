package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.*;

/**
 * Entité JPA représentant un objet du catalogue de la boutique (table {@code "Équipements"}).
 *
 * <p>Circuit des données :
 * Table {@code "Équipements"} (Supabase)
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.EquipementRepository}
 * {@literal <->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.EquipementResponse}
 * (ou {@link fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InventaireItemResponse} via {@link Possede}).
 */
@Entity
@Table(name = "\"Équipements\"")
public class Equipement {

    /** Clé primaire générée automatiquement par PostgreSQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"idEquipement\"")
    private Long idEquipement;

    /** Catégorie de l'équipement : {@code "arme"}, {@code "outil"} ou {@code "cosmétique"}. */
    @Column(name = "\"typeEquipement\"", nullable = false)
    private String typeEquipement;

    /** Prix de l'équipement en pièces d'or. */
    @Column(name = "\"prixEquipementPiece\"")
    private Long prixEquipementPiece = 0L;

    /** Prix de l'équipement en gemmes. */
    @Column(name = "\"prixEquipementGemmes\"")
    private Long prixEquipementGemmes = 0L;

    /** Nom affiché de l'équipement dans la boutique et l'inventaire. */
    @Column(name = "\"nomEquipement\"")
    private String nomEquipement;

    /** Description détaillée de l'effet ou de l'apparence de l'équipement. */
    @Column(name = "\"descriptionEquipement\"")
    private String descriptionEquipement;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public Equipement() {
    }

    public Equipement(String typeEquipement, Long prixEquipementPiece, Long prixEquipementGemmes, String nomEquipement, String descriptionEquipement) {
        this.typeEquipement = typeEquipement;
        this.prixEquipementPiece = prixEquipementPiece;
        this.prixEquipementGemmes = prixEquipementGemmes;
        this.nomEquipement = nomEquipement;
        this.descriptionEquipement = descriptionEquipement;
    }

    public Long getIdEquipement() {
        return idEquipement;
    }

    public String getTypeEquipement() {
        return typeEquipement;
    }

    public void setTypeEquipement(String typeEquipement) {
        this.typeEquipement = typeEquipement;
    }

    public Long getPrixEquipementPiece() {
        return prixEquipementPiece;
    }

    public void setPrixEquipementPiece(Long prixEquipementPiece) {
        this.prixEquipementPiece = prixEquipementPiece;
    }

    public Long getPrixEquipementGemmes() {
        return prixEquipementGemmes;
    }

    public void setPrixEquipementGemmes(Long prixEquipementGemmes) {
        this.prixEquipementGemmes = prixEquipementGemmes;
    }

    public String getNomEquipement() {
        return nomEquipement;
    }

    public void setNomEquipement(String nomEquipement) {
        this.nomEquipement = nomEquipement;
    }

    public String getDescriptionEquipement() {
        return descriptionEquipement;
    }

    public void setDescriptionEquipement(String descriptionEquipement) {
        this.descriptionEquipement = descriptionEquipement;
    }
}
