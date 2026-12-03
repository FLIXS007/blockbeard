package fr.iutlyon1.krakenbyte.blockbeard_backend.repository;

import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Dépôt Spring Data JPA pour accéder à la table {@code "Joueur"} sur Supabase.
 *
 * <p>Circuit des données :
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService},
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.JoueurService},
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.ArcadeService} et
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService}
 * {@literal <->} {@code JoueurRepository}
 * {@literal <->} table {@code "Joueur"} (PostgreSQL / Supabase).
 *
 * <p>Spring génère automatiquement les requêtes SQL à partir du nom de chaque méthode.
 */
@Repository
public interface JoueurRepository extends JpaRepository<Joueur, Long> {

    /** Recherche un joueur par son adresse électronique (utilisé lors de la connexion). */
    Optional<Joueur> findByMailJoueur(String mailJoueur);

    /** Recherche un joueur par son pseudonyme. */
    Optional<Joueur> findByNomJoueur(String nomJoueur);

    /**
     * Récupère les 10 meilleurs joueurs classés par meilleur score arcade décroissant,
     * en excluant les lignes où {@code recordArcade} serait nul (car PostgreSQL place les
     * valeurs nulles en premier lors d'un tri décroissant).
     */
    List<Joueur> findTop10ByRecordArcadeIsNotNullOrderByRecordArcadeDesc();

    /** Vérifie si une adresse électronique est déjà présente en base (inscription). */
    boolean existsByMailJoueur(String mailJoueur);

    /** Vérifie si un pseudonyme est déjà pris en base (inscription). */
    boolean existsByNomJoueur(String nomJoueur);

}
