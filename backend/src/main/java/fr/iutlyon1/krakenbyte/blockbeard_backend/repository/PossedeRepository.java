package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Possede;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PossedeId;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Dépôt Spring Data JPA pour accéder à l'inventaire des joueurs (table {@code "Possède"}).
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal <->} {@code PossedeRepository}
 * {@literal <->} table {@code "Possède"} (PostgreSQL / Supabase).
 *
 * <p>La clé primaire utilisée pour {@code findById} et {@code existsById} est {@link PossedeId}.
 */
@Repository
public interface PossedeRepository extends JpaRepository<Possede, PossedeId> {

    /**
     * Retourne tous les équipements possédés par un joueur donné (via {@code id.idPossesseur}).
     * {@code @EntityGraph} charge les équipements associés en une seule jointure SQL (évite les requêtes N+1).
     */
    @EntityGraph(attributePaths = {"equipement", "joueur"})
    List<Possede> findByIdIdPossesseur(Long idPossesseur);
}
