package fr.iutlyon1.krakenbyte.blockbeard_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * Clé primaire composée de la table d'association {@code "Possède"} (un couple joueur + équipement).
 *
 * <p>Lien avec les autres classes :
 * Intégrée dans {@link Possede} via l'annotation {@code @EmbeddedId}, et utilisée par
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PossedeRepository} et
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService} pour vérifier
 * rapidement si un joueur possède déjà un équipement donné.
 *
 * <p>JPA impose qu'une clé composée implémente {@link Serializable} ainsi que les méthodes
 * {@code equals} et {@code hashCode}.
 */
@Embeddable
public class PossedeId implements Serializable {

    /** Identifiant du joueur propriétaire (clé étrangère vers {@code "Joueur"}). */
    @Column(name = "\"idPossesseur\"")
    private Long idPossesseur;

    /** Identifiant de l'équipement possédé (clé étrangère vers {@code "Équipements"}). */
    @Column(name = "\"idEquipement\"")
    private Long idEquipement;

    /** Constructeur vide obligatoire pour JPA / Hibernate. */
    public PossedeId() {
    }

    public PossedeId(Long idPossesseur, Long idEquipement) {
        this.idPossesseur = idPossesseur;
        this.idEquipement = idEquipement;
    }

    public Long getIdPossesseur() {
        return idPossesseur;
    }

    public void setIdPossesseur(Long idPossesseur) {
        this.idPossesseur = idPossesseur;
    }

    public Long getIdEquipement() {
        return idEquipement;
    }

    public void setIdEquipement(Long idEquipement) {
        this.idEquipement = idEquipement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PossedeId possedeId = (PossedeId) o;
        return Objects.equals(idPossesseur, possedeId.idPossesseur)
                && Objects.equals(idEquipement, possedeId.idEquipement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPossesseur, idEquipement);
    }
}
