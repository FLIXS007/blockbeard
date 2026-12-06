package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ActionEquipementRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.EquipementResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InventaireItemResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Equipement;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Possede;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.PossedeId;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.EquipementRepository;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PossedeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Service métier gérant le catalogue de la boutique, l'inventaire des joueurs,
 * les achats (avec débit du porte-monnaie) et l'équipement des objets.
 *
 * <p>Circuit des données :
 * Jeu (boutique) ou interface web
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.BoutiqueController}
 * {@literal ->} {@code BoutiqueService}
 * {@literal ->} {@link EquipementRepository}, {@link PossedeRepository} et {@link JoueurRepository}
 * {@literal ->} tables {@code "Équipements"}, {@code "Possède"} et {@code "Joueur"} (Supabase).
 */
@Service
public class BoutiqueService {

    private final EquipementRepository equipementRepository;
    private final PossedeRepository possedeRepository;
    private final JoueurRepository joueurRepository;

    public BoutiqueService(
            EquipementRepository equipementRepository,
            PossedeRepository possedeRepository,
            JoueurRepository joueurRepository
    ) {
        this.equipementRepository = equipementRepository;
        this.possedeRepository = possedeRepository;
        this.joueurRepository = joueurRepository;
    }

    /** Convertit une entité {@link Equipement} en fiche article pour le catalogue. */
    private EquipementResponse toEquipementResponse(Equipement equipement) {
        return new EquipementResponse(
                equipement.getIdEquipement(),
                equipement.getTypeEquipement(),
                equipement.getPrixEquipementPiece(),
                equipement.getPrixEquipementGemmes(),
                equipement.getNomEquipement(),
                equipement.getDescriptionEquipement()
        );
    }

    /** Convertit une ligne d'inventaire {@link Possede} en réponse combinant l'objet et son état {@code estEquipe}. */
    private InventaireItemResponse toInventaireResponse(Possede possede) {
        Equipement equipement = possede.getEquipement();
        return new InventaireItemResponse(
                equipement.getIdEquipement(),
                equipement.getNomEquipement(),
                equipement.getTypeEquipement(),
                equipement.getDescriptionEquipement(),
                possede.getEstEquipe()
        );
    }

    /**
     * Retourne les équipements du catalogue, soit en entier, soit filtrés par catégorie
     * ({@code "arme"}, {@code "outil"} ou {@code "cosmétique"}).
     */
    public List<EquipementResponse> getCatalogue(String typeEquipement) {
        List<Equipement> equipements;
        if (typeEquipement == null || typeEquipement.isBlank()) {
            equipements = equipementRepository.findAll();
        } else {
            equipements = equipementRepository.findByTypeEquipement(typeEquipement.trim().toLowerCase());
        }

        ArrayList<EquipementResponse> resultat = new ArrayList<>();
        for (Equipement equipement : equipements) {
            resultat.add(toEquipementResponse(equipement));
        }
        return resultat;
    }

    /** Retourne tous les équipements possédés par un joueur précis. */
    public List<InventaireItemResponse> getInventaireJoueur(Long idJoueur) {
        if (!joueurRepository.existsById(idJoueur)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable.");
        }

        ArrayList<InventaireItemResponse> inventaire = new ArrayList<>();
        for (Possede possede : possedeRepository.findByIdIdPossesseur(idJoueur)) {
            inventaire.add(toInventaireResponse(possede));
        }
        return inventaire;
    }

    /**
     * Achète un équipement en gemmes : vérifie que le joueur ne le possède pas déjà,
     * vérifie son solde dans {@code porteMonnaie}, débite ses gemmes et ajoute l'objet à son inventaire.
     *
     * <p>L'annotation {@code @Transactional} évite qu'un joueur soit débité sans recevoir l'objet
     * en cas d'incident lors de l'enregistrement.
     */
    @Transactional
    public InventaireItemResponse acheterEquipement(ActionEquipementRequest request) {
        // 1. Validation des identifiants reçus
        if (request == null || request.idJoueur() == null || request.idEquipement() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur et de l'équipement sont obligatoires.");
        }

        // 2. Récupération du joueur et de l'équipement en base
        Joueur joueur = joueurRepository.findById(request.idJoueur())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable."));

        Equipement equipement = equipementRepository.findById(request.idEquipement())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable."));

        // 3. Vérification qu'il ne possède pas déjà cet article
        PossedeId possedeId = new PossedeId(joueur.getIdJoueur(), equipement.getIdEquipement());
        if (possedeRepository.existsById(possedeId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le joueur possède déjà cet équipement.");
        }

        // 4. Contrôle du porte-monnaie du joueur (en gemmes)
        long soldeActuel = joueur.getPorteMonnaie() != null ? joueur.getPorteMonnaie() : 0L;
        long prixGemmes = equipement.getPrixEquipementGemmes() != null ? equipement.getPrixEquipementGemmes() : 0L;

        if (soldeActuel < prixGemmes) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde de gemmes insuffisant.");
        }

        // 5. Débit des gemmes et ajout de l'objet dans la table "Possède" (non équipé par défaut)
        joueur.setPorteMonnaie(soldeActuel - prixGemmes);
        joueurRepository.save(joueur);

        Possede nouveauPossede = new Possede(joueur, equipement, false);
        Possede sauvegarde = possedeRepository.save(nouveauPossede);

        return toInventaireResponse(sauvegarde);
    }

    /**
     * Équipe un objet déjà présent dans l'inventaire du joueur en déséquipant d'abord
     * tout autre objet de la même catégorie (une seule arme, un seul outil, un seul cosmétique actif).
     */
    @Transactional
    public InventaireItemResponse equiperObjet(ActionEquipementRequest request) {
        if (request == null || request.idJoueur() == null || request.idEquipement() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du joueur et de l'équipement sont obligatoires.");
        }

        // 1. Vérification que l'objet appartient bien au joueur
        PossedeId possedeId = new PossedeId(request.idJoueur(), request.idEquipement());
        Possede objetAEquiper = possedeRepository.findById(possedeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cet équipement n'est pas dans l'inventaire du joueur."));

        String typeCible = objetAEquiper.getEquipement().getTypeEquipement();

        // 2. Déséquipement des autres objets du même type actuellement portés
        for (Possede possede : possedeRepository.findByIdIdPossesseur(request.idJoueur())) {
            if (!possedeId.equals(possede.getId())
                    && Objects.equals(possede.getEquipement().getTypeEquipement(), typeCible)
                    && Boolean.TRUE.equals(possede.getEstEquipe())) {
                possede.setEstEquipe(false);
                possedeRepository.save(possede);
            }
        }

        // 3. Activation de l'équipement choisi et sauvegarde dans "Possède" (si pas déjà actif)
        if (!Boolean.TRUE.equals(objetAEquiper.getEstEquipe())) {
            objetAEquiper.setEstEquipe(true);
            objetAEquiper = possedeRepository.save(objetAEquiper);
        }

        return toInventaireResponse(objetAEquiper);
    }
}
