package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeArcade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Dépôt Spring Data JPA pour lire et enregistrer les parties de la table {@code "PartieModeArcade"}.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService}
 * {@literal <->} {@code PartieModeArcadeRepository}
 * {@literal <->} tables {@code "PartieModeArcade"} et {@code "A_joue"} (PostgreSQL / Supabase).
 */
@Repository
public interface PartieModeArcadeRepository extends JpaRepository<PartieModeArcade, Long> {

    /**
     * Récupère tout l'historique des parties arcade d'un joueur précis (en passant par
     * la table de liaison {@code "A_joue"}), de la plus récente à la plus ancienne.
     */
    List<PartieModeArcade> findByJoueursIdJoueurOrderByDatePartieDesc(Long idJoueur);
}
