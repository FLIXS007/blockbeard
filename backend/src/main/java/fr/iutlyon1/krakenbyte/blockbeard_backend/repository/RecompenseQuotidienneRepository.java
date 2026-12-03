package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.RecompenseQuotidienne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Dépôt Spring Data JPA pour accéder à la table {@code "RecompensesQuotidiennes"} sur Supabase.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.RecompenseQuotidienneService}
 * {@literal <->} {@code RecompenseQuotidienneRepository}
 * {@literal <->} table {@code "RecompensesQuotidiennes"} (PostgreSQL / Supabase).
 */
@Repository
public interface RecompenseQuotidienneRepository extends JpaRepository<RecompenseQuotidienne, Long> {

    /**
     * Récupère la ligne de suivi la plus récente pour un joueur donné
     * (évite toute erreur si plusieurs lignes existent en base pour le même joueur).
     */
    Optional<RecompenseQuotidienne> findFirstByJoueurIdJoueurOrderByIdRecompenseDesc(Long idJoueur);
}
