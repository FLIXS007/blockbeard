package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.RecompenseQuotidienneRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.RecompenseQuotidienneResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.RecompenseQuotidienne;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.RecompenseQuotidienneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

/**
 * Service métier gérant le calendrier des récompenses quotidiennes sur un cycle de 7 jours.
 *
 * <p>Circuit des données :
 * {@code accueil.html} ({@code src/ui/accueil.js})
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.RecompenseQuotidienneController}
 * {@literal ->} {@code RecompenseQuotidienneService}
 * {@literal ->} {@link RecompenseQuotidienneRepository} et {@link JoueurRepository}
 * {@literal ->} tables {@code "RecompensesQuotidiennes"} et {@code "Joueur"} (Supabase).
 *
 * <p>Règles appliquées :
 * <ul>
 *   <li>Barème inspiré de {@code RecompensesQuotidienne.java} (cœur du jeu) : 15, 20, 25, 50, 100, 150, 200.</li>
 *   <li>Une seule récupération par jour calendaire (heure de Paris, y compris si le serveur tourne en UTC).</li>
 *   <li>Si le joueur se connecte le lendemain, il avance au jour suivant (retour au jour 1 après le jour 7).</li>
 *   <li>S'il manque au moins une journée complète, la série repart au jour 1.</li>
 * </ul>
 */
@Service
public class RecompenseQuotidienneService {

    /** Gains accordés pour chacun des 7 jours consécutifs de connexion. */
    private static final List<Long> BAREME_JOURS = List.of(15L, 20L, 25L, 50L, 100L, 150L, 200L);

    /** Fuseau horaire de référence pour le changement de journée à minuit. */
    private static final ZoneId FUSEAU_PARIS = ZoneId.of("Europe/Paris");

    /** Année et mois fixes utilisés pour ranger le numéro du jour (1 à 7) dans une colonne date SQL. */
    private static final int ANNEE_REFERENCE = 2000;
    private static final int MOIS_REFERENCE = 1;

    private final RecompenseQuotidienneRepository recompenseQuotidienneRepository;
    private final JoueurRepository joueurRepository;

    public RecompenseQuotidienneService(
            RecompenseQuotidienneRepository recompenseQuotidienneRepository,
            JoueurRepository joueurRepository
    ) {
        this.recompenseQuotidienneRepository = recompenseQuotidienneRepository;
        this.joueurRepository = joueurRepository;
    }

    /**
     * Transforme un numéro de jour (1 à 7) en date technique ({@code 2000-01-01} à {@code 2000-01-07})
     * afin de respecter le type {@code timestamp without time zone} de Supabase sans modifier la base.
     */
    private LocalDateTime encoderJourEnDate(int jour) {
        int jourBorne = Math.max(1, Math.min(BAREME_JOURS.size(), jour));
        return LocalDateTime.of(ANNEE_REFERENCE, MOIS_REFERENCE, jourBorne, 0, 0);
    }

    /**
     * Extrait le numéro de jour (1 à 7) depuis la date technique enregistrée dans {@code "jourActuel"}.
     */
    private int lireJourDepuisDate(LocalDateTime dateStockee) {
        if (dateStockee == null) {
            return 0;
        }
        int jour = dateStockee.getDayOfMonth();
        if (jour < 1 || jour > BAREME_JOURS.size()) {
            return 1;
        }
        return jour;
    }

    /**
     * Calcule quel jour du cycle (1 à 7) est concerné et si le joueur peut récupérer aujourd'hui.
     */
    private int calculerProchainJour(Optional<RecompenseQuotidienne> optRecompense, LocalDate aujourdhui) {
        if (optRecompense.isEmpty()) {
            return 1;
        }

        RecompenseQuotidienne recompense = optRecompense.get();
        LocalDateTime derniere = recompense.getDerniereRecuperation();
        if (derniere == null) {
            return 1;
        }

        LocalDate dateDerniere = derniere.toLocalDate();
        int dernierJourValide = lireJourDepuisDate(recompense.getJourActuel());
        if (dernierJourValide == 0) {
            dernierJourValide = 1;
        }

        // Déjà récupéré aujourd'hui : on garde le numéro du jour validé aujourd'hui
        if (!dateDerniere.isBefore(aujourdhui)) {
            return dernierJourValide;
        }

        // Dernière récupération hier : on passe au jour suivant (ou retour au jour 1 après le jour 7)
        if (dateDerniere.equals(aujourdhui.minusDays(1))) {
            return (dernierJourValide >= BAREME_JOURS.size()) ? 1 : dernierJourValide + 1;
        }

        // Au moins un jour manqué : la série recommence au jour 1
        return 1;
    }

    /** Indique si la récompense d'aujourd'hui n'a pas encore été prise. */
    private boolean peutRecupererAujourdhui(Optional<RecompenseQuotidienne> optRecompense, LocalDate aujourdhui) {
        if (optRecompense.isEmpty() || optRecompense.get().getDerniereRecuperation() == null) {
            return true;
        }
        LocalDate dateDerniere = optRecompense.get().getDerniereRecuperation().toLocalDate();
        return dateDerniere.isBefore(aujourdhui);
    }

    /**
     * Consulte l'état du calendrier quotidien d'un joueur sans modifier la base de données.
     */
    public RecompenseQuotidienneResponse consulterEtat(Long idJoueur) {
        if (idJoueur == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur est obligatoire.");
        }

        Joueur joueur = joueurRepository.findById(idJoueur)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable."));

        Optional<RecompenseQuotidienne> optRecompense =
                recompenseQuotidienneRepository.findFirstByJoueurIdJoueurOrderByIdRecompenseDesc(idJoueur);

        LocalDate aujourdhui = LocalDate.now(FUSEAU_PARIS);
        int jourActuel = calculerProchainJour(optRecompense, aujourdhui);
        boolean peutRecuperer = peutRecupererAujourdhui(optRecompense, aujourdhui);
        long soldeActuel = joueur.getPorteMonnaie() != null ? joueur.getPorteMonnaie() : 0L;
        LocalDateTime derniere = optRecompense.map(RecompenseQuotidienne::getDerniereRecuperation).orElse(null);

        long montantJour = BAREME_JOURS.get(jourActuel - 1);
        String message = peutRecuperer
                ? "Récompense du jour " + jourActuel + " disponible (+" + montantJour + ")."
                : "Récompense du jour déjà récupérée. Reviens demain !";

        return new RecompenseQuotidienneResponse(
                joueur.getIdJoueur(),
                jourActuel,
                montantJour,
                peutRecuperer,
                soldeActuel,
                0L,
                derniere,
                BAREME_JOURS,
                message
        );
    }

    /**
     * Attribue la récompense du jour au joueur, crédite son porte-monnaie et enregistre
     * la date de récupération sur Supabase.
     *
     * <p>L'annotation {@code @Transactional} garantit que le crédit du joueur et la mise à jour
     * de {@code "RecompensesQuotidiennes"} réussissent ensemble ou sont annulés ensemble.
     */
    @Transactional
    public RecompenseQuotidienneResponse reclamerRecompense(RecompenseQuotidienneRequest request) {
        // 1. Validation de la requête reçue
        if (request == null || request.idJoueur() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur est obligatoire.");
        }

        // 2. Récupération du joueur et de son suivi quotidien éventuel
        Joueur joueur = joueurRepository.findById(request.idJoueur())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable."));

        Optional<RecompenseQuotidienne> optRecompense =
                recompenseQuotidienneRepository.findFirstByJoueurIdJoueurOrderByIdRecompenseDesc(request.idJoueur());

        LocalDateTime maintenant = LocalDateTime.now(FUSEAU_PARIS);
        LocalDate aujourdhui = maintenant.toLocalDate();

        // 3. Blocage si le joueur a déjà pris sa récompense aujourd'hui
        if (!peutRecupererAujourdhui(optRecompense, aujourdhui)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Vous avez déjà récupéré votre récompense quotidienne aujourd'hui."
            );
        }

        // 4. Calcul du jour atteint et du gain associé
        int jourReclame = calculerProchainJour(optRecompense, aujourdhui);
        long montantGagne = BAREME_JOURS.get(jourReclame - 1);

        // 5. Crédit du porte-monnaie dans la table "Joueur"
        long soldeActuel = joueur.getPorteMonnaie() != null ? joueur.getPorteMonnaie() : 0L;
        long nouveauSolde = soldeActuel + montantGagne;
        joueur.setPorteMonnaie(nouveauSolde);
        joueurRepository.save(joueur);

        // 6. Création ou mise à jour de la ligne dans "RecompensesQuotidiennes"
        RecompenseQuotidienne suivi = optRecompense.orElseGet(RecompenseQuotidienne::new);
        suivi.setJoueur(joueur);
        suivi.setJourActuel(encoderJourEnDate(jourReclame));
        suivi.setDerniereRecuperation(maintenant);
        recompenseQuotidienneRepository.save(suivi);

        return new RecompenseQuotidienneResponse(
                joueur.getIdJoueur(),
                jourReclame,
                montantGagne,
                false,
                nouveauSolde,
                montantGagne,
                maintenant,
                BAREME_JOURS,
                "Bravo ! Tu as reçu +" + montantGagne + " pour le jour " + jourReclame + "."
        );
    }
}
