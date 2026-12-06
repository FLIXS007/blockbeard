package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeEditeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Dépôt Spring Data JPA pour accéder aux niveaux communautaires de la table {@code "PartieModeEditeur"}.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService}
 * {@literal <->} {@code PartieModeEditeurRepository}
 * {@literal <->} table {@code "PartieModeEditeur"} (PostgreSQL / Supabase).
 *
 * <p>Toutes les listes chargent le créateur en une seule requête SQL ({@code JOIN FETCH})
 * afin d'éviter le problème de performances des requêtes multiples (N+1) sur Supabase,
 * et protègent le tri par popularité contre les valeurs {@code nbLike} nulles ({@code COALESCE}).
 */
@Repository
public interface PartieModeEditeurRepository extends JpaRepository<PartieModeEditeur, Long> {

    /** Récupère tous les niveaux publiés, des plus récents aux plus anciens (en 1 seule requête). */
    @Query("SELECT p FROM PartieModeEditeur p JOIN FETCH p.createur ORDER BY p.dateCreation DESC, p.idPartieModeEditeur DESC")
    List<PartieModeEditeur> findAllByOrderByDateCreationDescIdPartieModeEditeurDesc();

    /** Récupère tous les niveaux publiés, des plus appréciés aux moins appréciés (en évitant les valeurs nulles en tête). */
    @Query("SELECT p FROM PartieModeEditeur p JOIN FETCH p.createur ORDER BY COALESCE(p.nbLike, 0) DESC, p.idPartieModeEditeur DESC")
    List<PartieModeEditeur> findAllByOrderByNbLikeDescIdPartieModeEditeurDesc();

    /** Recherche des niveaux dont le titre contient un mot-clé (sans tenir compte des majuscules). */
    @Query("SELECT p FROM PartieModeEditeur p JOIN FETCH p.createur WHERE LOWER(p.titrePartie) LIKE LOWER(CONCAT('%', :recherche, '%')) ORDER BY COALESCE(p.nbLike, 0) DESC, p.idPartieModeEditeur DESC")
    List<PartieModeEditeur> findByTitrePartieContainingIgnoreCaseOrderByNbLikeDesc(@Param("recherche") String recherche);

    /** Récupère tous les niveaux créés par un joueur précis, du plus récent au plus ancien. */
    @Query("SELECT p FROM PartieModeEditeur p JOIN FETCH p.createur WHERE p.createur.idJoueur = :idCreateur ORDER BY p.dateCreation DESC, p.idPartieModeEditeur DESC")
    List<PartieModeEditeur> findByCreateurIdJoueurOrderByDateCreationDescIdPartieModeEditeurDesc(@Param("idCreateur") Long idCreateur);
}
