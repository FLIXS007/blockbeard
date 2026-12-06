package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ClassementResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.PartieArcadeResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ScoreArcadeRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeArcade;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeArcadeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

/**
 * Service métier gérant les scores du mode arcade, le classement général et l'historique d'un joueur.
 *
 * <p>Circuit des données :
 * Fin de partie / page de classement
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.ArcadeController}
 * {@literal ->} {@code ArcadeService}
 * {@literal ->} {@link PartieModeArcadeRepository} et {@link JoueurRepository}
 * {@literal ->} tables {@code "PartieModeArcade"}, {@code "A_joue"} et {@code "Joueur"} (Supabase).
 */
@Service
public class ArcadeService {

    private final PartieModeArcadeRepository partieModeArcadeRepository;
    private final JoueurRepository joueurRepository;

    public ArcadeService(PartieModeArcadeRepository partieModeArcadeRepository, JoueurRepository joueurRepository) {
        this.partieModeArcadeRepository = partieModeArcadeRepository;
        this.joueurRepository = joueurRepository;
    }

    /** Convertit une entité {@link PartieModeArcade} en réponse prête pour le JSON. */
    private PartieArcadeResponse toPartieResponse(PartieModeArcade partie) {
        return new PartieArcadeResponse(
                partie.getIdPartieModeArcade(),
                partie.getScore(),
                partie.getDatePartie()
        );
    }

    /** Extrait uniquement le pseudo et le meilleur score pour le tableau de classement. */
    private ClassementResponse toClassementResponse(Joueur joueur) {
        return new ClassementResponse(
                joueur.getNomJoueur(),
                joueur.getRecordArcade()
        );
    }

    /**
     * Enregistre une nouvelle partie arcade, met à jour le meilleur score du joueur s'il est battu
     * et crédite les éventuelles gemmes gagnées en fin de partie dans son porte-monnaie.
     *
     * <p>L'annotation {@code @Transactional} garantit que l'enregistrement de la partie,
     * du lien dans {@code "A_joue"}, du nouveau record et du crédit de gemmes réussissent ensemble
     * ou sont annulés ensemble en cas d'erreur.
     */
    @Transactional
    public PartieArcadeResponse enregistrerScore(ScoreArcadeRequest request) {
        // 1. Validation des données reçues
        if (request == null || request.idJoueur() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur est obligatoire.");
        }
        if (request.score() == null || request.score() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le score doit être positif ou nul.");
        }
        if (request.gemmesGagnees() != null && request.gemmesGagnees() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Les gemmes gagnées doivent être positives ou nulles.");
        }

        // 2. Récupération du joueur concerné dans la table "Joueur"
        Joueur joueur = joueurRepository.findById(request.idJoueur())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable."));

        // 3. Création de la partie + liaison avec le joueur (insère dans "PartieModeArcade" et "A_joue")
        PartieModeArcade nouvellePartie = new PartieModeArcade(request.score());
        nouvellePartie.getJoueurs().add(joueur);
        PartieModeArcade partieSauvegardee = partieModeArcadeRepository.save(nouvellePartie);

        // 4. Mise à jour du record personnel et/ou crédit des gemmes gagnées
        boolean joueurModifie = false;
        if (joueur.getRecordArcade() == null || request.score() > joueur.getRecordArcade()) {
            joueur.setRecordArcade(request.score());
            joueurModifie = true;
        }
        if (request.gemmesGagnees() != null && request.gemmesGagnees() > 0) {
            long soldeActuel = joueur.getPorteMonnaie() != null ? joueur.getPorteMonnaie() : 0L;
            joueur.setPorteMonnaie(soldeActuel + request.gemmesGagnees());
            joueurModifie = true;
        }
        if (joueurModifie) {
            joueurRepository.save(joueur);
        }

        return toPartieResponse(partieSauvegardee);
    }

    /**
     * Renvoie le classement des 10 meilleurs joueurs selon leur meilleur score arcade décroissant.
     */
    public List<ClassementResponse> getClassementTop10() {
        ArrayList<ClassementResponse> listeClassement = new ArrayList<>();

        for (Joueur joueur : joueurRepository.findTop10ByRecordArcadeIsNotNullOrderByRecordArcadeDesc()) {
            listeClassement.add(toClassementResponse(joueur));
        }
        return listeClassement;
    }

    /**
     * Renvoie l'historique complet des parties arcade d'un joueur, de la plus récente à la plus ancienne.
     */
    public List<PartieArcadeResponse> getHistoriqueJoueur(Long idJoueur) {
        if (!joueurRepository.existsById(idJoueur)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable.");
        }

        ArrayList<PartieArcadeResponse> historique = new ArrayList<>();

        for (PartieModeArcade partie : partieModeArcadeRepository.findByJoueursIdJoueurOrderByDatePartieDesc(idJoueur)) {
            historique.add(toPartieResponse(partie));
        }
        return historique;
    }
}
