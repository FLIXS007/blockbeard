package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeEditeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Dépôt Spring Data JPA pour accéder aux niveaux communautaires de la table {@code "PartieModeEditeur"}.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService}
 * {@literal <->} {@code PartieModeEditeurRepository}
 * {@literal <->} table {@code "PartieModeEditeur"} (PostgreSQL / Supabase).
 */
@Repository
public interface PartieModeEditeurRepository extends JpaRepository<PartieModeEditeur, Long> {

    /** Récupère tous les niveaux publiés, des plus récents aux plus anciens. */
    List<PartieModeEditeur> findAllByOrderByDateCreationDescIdPartieModeEditeurDesc();

    /** Récupère tous les niveaux publiés, des plus appréciés aux moins appréciés. */
    List<PartieModeEditeur> findAllByOrderByNbLikeDescIdPartieModeEditeurDesc();

    /** Recherche des niveaux dont le titre contient un mot-clé (sans tenir compte des majuscules). */
    List<PartieModeEditeur> findByTitrePartieContainingIgnoreCaseOrderByNbLikeDesc(String recherche);

    /** Récupère tous les niveaux créés par un joueur précis, du plus récent au plus ancien. */
    List<PartieModeEditeur> findByCreateurIdJoueurOrderByDateCreationDescIdPartieModeEditeurDesc(Long idCreateur);
}
