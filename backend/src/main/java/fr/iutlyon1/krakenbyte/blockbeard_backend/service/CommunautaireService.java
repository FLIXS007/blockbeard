package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.CreationNiveauRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.NiveauEditeurResumeResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ReussiteNiveauRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PartieModeEditeur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PartieModeEditeurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Service métier gérant le mode communautaire : publication de niveaux personnalisés,
 * consultation de la galerie, chargement d'un niveau, mentions « j'aime », suivi du temps moyen
 * et suppression par le créateur.
 *
 * <p>Circuit des données :
 * Page communautaire / éditeur de niveaux
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.CommunautaireController}
 * {@literal ->} {@code CommunautaireService}
 * {@literal ->} {@link PartieModeEditeurRepository} et {@link JoueurRepository}
 * {@literal ->} tables {@code "PartieModeEditeur"} et {@code "Joueur"} (Supabase).
 */
@Service
public class CommunautaireService {

    private static final int LONGUEUR_MAX_TITRE = 100;

    private final PartieModeEditeurRepository partieModeEditeurRepository;
    private final JoueurRepository joueurRepository;
    private final ObjectMapper objectMapper;

    public CommunautaireService(
            PartieModeEditeurRepository partieModeEditeurRepository,
            JoueurRepository joueurRepository,
            ObjectMapper objectMapper
    ) {
        this.partieModeEditeurRepository = partieModeEditeurRepository;
        this.joueurRepository = joueurRepository;
        this.objectMapper = objectMapper;
    }

    /** Convertit une entité {@link PartieModeEditeur} en fiche résumée pour les listes. */
    private NiveauEditeurResumeResponse toResumeResponse(PartieModeEditeur niveau) {
        return new NiveauEditeurResumeResponse(
                niveau.getIdPartieModeEditeur(),
                niveau.getCreateur().getIdJoueur(),
                niveau.getCreateur().getNomJoueur(),
                niveau.getTitrePartie(),
                niveau.getDateCreation(),
                niveau.getNbLike() != null ? niveau.getNbLike() : 0L,
                niveau.getTempsMoyen() != null ? niveau.getTempsMoyen() : 0L,
                niveau.getNbReussites() != null ? niveau.getNbReussites() : 0L
        );
    }

    /** Convertit une entité {@link PartieModeEditeur} en fiche complète incluant le JSON de la carte. */
    private NiveauEditeurResponse toDetailResponse(PartieModeEditeur niveau) {
        JsonNode contenuJson = null;
        if (niveau.getContenuNiveau() != null && !niveau.getContenuNiveau().isBlank()) {
            try {
                contenuJson = objectMapper.readTree(niveau.getContenuNiveau());
            } catch (RuntimeException ex) {
                throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Le contenu JSON de ce niveau est illisible."
                );
            }
        }

        return new NiveauEditeurResponse(
                niveau.getIdPartieModeEditeur(),
                niveau.getCreateur().getIdJoueur(),
                niveau.getCreateur().getNomJoueur(),
                niveau.getTitrePartie(),
                niveau.getDateCreation(),
                niveau.getNbLike() != null ? niveau.getNbLike() : 0L,
                niveau.getTempsMoyen() != null ? niveau.getTempsMoyen() : 0L,
                niveau.getNbReussites() != null ? niveau.getNbReussites() : 0L,
                contenuJson
        );
    }

    /**
     * Renvoie la galerie des niveaux communautaires, avec recherche facultative par titre
     * ou tri par popularité ({@code "likes"}) ou par nouveauté (par défaut).
     */
    public List<NiveauEditeurResumeResponse> listerNiveaux(String tri, String recherche) {
        List<PartieModeEditeur> niveaux;

        if (recherche != null && !recherche.isBlank()) {
            niveaux = partieModeEditeurRepository
                    .findByTitrePartieContainingIgnoreCaseOrderByNbLikeDesc(recherche.trim());
        } else if ("likes".equalsIgnoreCase(tri)) {
            niveaux = partieModeEditeurRepository.findAllByOrderByNbLikeDescIdPartieModeEditeurDesc();
        } else {
            niveaux = partieModeEditeurRepository.findAllByOrderByDateCreationDescIdPartieModeEditeurDesc();
        }

        ArrayList<NiveauEditeurResumeResponse> resultat = new ArrayList<>();
        for (PartieModeEditeur niveau : niveaux) {
            resultat.add(toResumeResponse(niveau));
        }
        return resultat;
    }

    /** Renvoie tous les niveaux publiés par un créateur précis. */
    public List<NiveauEditeurResumeResponse> listerNiveauxJoueur(Long idJoueur) {
        if (!joueurRepository.existsById(idJoueur)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable.");
        }

        ArrayList<NiveauEditeurResumeResponse> resultat = new ArrayList<>();
        for (PartieModeEditeur niveau :
                partieModeEditeurRepository.findByCreateurIdJoueurOrderByDateCreationDescIdPartieModeEditeurDesc(idJoueur)) {
            resultat.add(toResumeResponse(niveau));
        }
        return resultat;
    }

    /** Charge un niveau communautaire complet (avec sa structure JSON) pour y jouer. */
    public NiveauEditeurResponse getNiveauParId(Long idNiveau) {
        PartieModeEditeur niveau = partieModeEditeurRepository.findById(idNiveau)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Niveau introuvable."));
        return toDetailResponse(niveau);
    }

    /**
     * Publie un nouveau niveau communautaire après avoir vérifié le titre, la présence du créateur
     * et la validité du JSON décrivant le niveau.
     */
    @Transactional
    public NiveauEditeurResponse publierNiveau(CreationNiveauRequest request) {
        // 1. Validation des champs obligatoires
        if (request == null || request.idCreateur() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du créateur est obligatoire.");
        }
        if (request.titrePartie() == null || request.titrePartie().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le titre du niveau est obligatoire.");
        }
        String titreNettoye = request.titrePartie().trim();
        if (titreNettoye.length() > LONGUEUR_MAX_TITRE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le titre du niveau ne doit pas dépasser " + LONGUEUR_MAX_TITRE + " caractères."
            );
        }
        if (request.contenuNiveau() == null
                || request.contenuNiveau().isNull()
                || (!request.contenuNiveau().isObject() && !request.contenuNiveau().isArray())
                || request.contenuNiveau().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le contenu du niveau doit être un objet ou un tableau JSON non vide."
            );
        }

        // 2. Vérification de l'existence du créateur dans la table "Joueur"
        Joueur createur = joueurRepository.findById(request.idCreateur())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Créateur introuvable."));

        // 3. Transformation du JSON reçu en texte JSON valide pour la colonne jsonb
        String contenuJson = objectMapper.writeValueAsString(request.contenuNiveau());

        // 4. Création et sauvegarde du niveau dans "PartieModeEditeur"
        PartieModeEditeur nouveauNiveau = new PartieModeEditeur(
                createur,
                titreNettoye,
                contenuJson
        );
        PartieModeEditeur sauvegarde = partieModeEditeurRepository.save(nouveauNiveau);

        return toDetailResponse(sauvegarde);
    }

    /**
     * Ajoute une mention « j'aime » à un niveau communautaire existant.
     *
     * <p>Note : la table actuelle stocke uniquement un compteur global ; si vous souhaitez
     * limiter à un vote par joueur plus tard, il suffira d'ajouter une table de liaison dédiée.
     */
    @Transactional
    public NiveauEditeurResumeResponse aimerNiveau(Long idNiveau) {
        PartieModeEditeur niveau = partieModeEditeurRepository.findById(idNiveau)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Niveau introuvable."));

        long likesActuels = niveau.getNbLike() != null ? niveau.getNbLike() : 0L;
        niveau.setNbLike(likesActuels + 1L);

        PartieModeEditeur sauvegarde = partieModeEditeurRepository.save(niveau);
        return toResumeResponse(sauvegarde);
    }

    /**
     * Enregistre la réussite d'un joueur sur ce niveau et recalcule automatiquement
     * le temps moyen de complétion (arrondi à la seconde la plus proche).
     */
    @Transactional
    public NiveauEditeurResumeResponse enregistrerReussite(Long idNiveau, ReussiteNiveauRequest request) {
        if (request == null || request.tempsPartie() == null || request.tempsPartie() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le temps de la partie doit être positif ou nul.");
        }

        PartieModeEditeur niveau = partieModeEditeurRepository.findById(idNiveau)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Niveau introuvable."));

        long nbReussitesActuel = niveau.getNbReussites() != null ? niveau.getNbReussites() : 0L;
        long tempsMoyenActuel = niveau.getTempsMoyen() != null ? niveau.getTempsMoyen() : 0L;

        // Calcul de la nouvelle moyenne arrondie sur l'ensemble des réussites
        long nouveauTempsMoyen = Math.round(
                ((double) (tempsMoyenActuel * nbReussitesActuel) + request.tempsPartie()) / (nbReussitesActuel + 1L)
        );

        niveau.setNbReussites(nbReussitesActuel + 1L);
        niveau.setTempsMoyen(nouveauTempsMoyen);

        PartieModeEditeur sauvegarde = partieModeEditeurRepository.save(niveau);
        return toResumeResponse(sauvegarde);
    }

    /**
     * Supprime un niveau communautaire uniquement si l'identifiant fourni correspond à son créateur.
     */
    @Transactional
    public void supprimerNiveau(Long idNiveau, Long idJoueur) {
        if (idJoueur == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur est obligatoire.");
        }

        PartieModeEditeur niveau = partieModeEditeurRepository.findById(idNiveau)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Niveau introuvable."));

        if (!Objects.equals(niveau.getCreateur().getIdJoueur(), idJoueur)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Seul le créateur peut supprimer ce niveau.");
        }

        partieModeEditeurRepository.delete(niveau);
    }
}
