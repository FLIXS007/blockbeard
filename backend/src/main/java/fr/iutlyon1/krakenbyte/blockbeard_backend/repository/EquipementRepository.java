package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Dépôt Spring Data JPA pour accéder au catalogue de la table {@code "Équipements"}.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal <->} {@code EquipementRepository}
 * {@literal <->} table {@code "Équipements"} (PostgreSQL / Supabase).
 */
@Repository
public interface EquipementRepository extends JpaRepository<Equipement, Long> {

    /** Retourne uniquement les équipements correspondant à une catégorie donnée ({@code "arme"}, {@code "outil"}, {@code "cosmétique"}). */
    List<Equipement> findByTypeEquipement(String typeEquipement);
}
