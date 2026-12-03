package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.ActionEquipementRequest;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.EquipementResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.InventaireItemResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.service.BoutiqueService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur HTTP exposant les routes de la boutique et de l'inventaire ({@code /api/boutique/...}).
 *
 * <p>Circuit des données :
 * Jeu (boutique) ou interface web
 * {@literal ->} {@code BoutiqueController}
 * {@literal ->} {@link BoutiqueService}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.EquipementRepository},
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.PossedeRepository} et
 * {@link fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository}
 * {@literal ->} tables {@code "Équipements"}, {@code "Possède"} et {@code "Joueur"} (Supabase).
 */
@RestController
@RequestMapping("/api/boutique")
@CrossOrigin(origins = "*")
public class BoutiqueController {

    private final BoutiqueService boutiqueService;

    public BoutiqueController(BoutiqueService boutiqueService) {
        this.boutiqueService = boutiqueService;
    }

    /**
     * Route {@code GET /api/boutique/equipements} : renvoie tout le catalogue, ou uniquement
     * une catégorie si le paramètre facultatif {@code ?type=...} est fourni.
     */
    @GetMapping("/equipements")
    public List<EquipementResponse> getCatalogue(@RequestParam(required = false) String type) {
        return boutiqueService.getCatalogue(type);
    }

    /** Route {@code GET /api/boutique/inventaire/{idJoueur}} : renvoie les équipements possédés par le joueur. */
    @GetMapping("/inventaire/{idJoueur}")
    public List<InventaireItemResponse> getInventaireJoueur(@PathVariable Long idJoueur) {
        return boutiqueService.getInventaireJoueur(idJoueur);
    }

    /**
     * Route {@code POST /api/boutique/acheter} : achète un équipement en débitant les pièces du joueur
     * et l'ajoute à son inventaire (renvoie HTTP 201).
     */
    @PostMapping("/acheter")
    @ResponseStatus(HttpStatus.CREATED)
    public InventaireItemResponse acheterEquipement(@RequestBody ActionEquipementRequest request) {
        return boutiqueService.acheterEquipement(request);
    }

    /**
     * Route {@code PUT /api/boutique/equiper} : active un objet de l'inventaire du joueur
     * et déséquipe l'éventuel autre objet déjà porté dans la même catégorie.
     */
    @PutMapping("/equiper")
    public InventaireItemResponse equiperObjet(@RequestBody ActionEquipementRequest request) {
        return boutiqueService.equiperObjet(request);
    }
}
