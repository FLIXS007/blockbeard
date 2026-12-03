package fr.iutlyon1.krakenbyte.blockbeard_backend.service;

import fr.iutlyon1.krakenbyte.blockbeard_backend.dto.JoueurResponse;
import fr.iutlyon1.krakenbyte.blockbeard_backend.model.Joueur;
import fr.iutlyon1.krakenbyte.blockbeard_backend.repository.JoueurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

/**
 * Service métier chargé de consulter les profils publics des joueurs.
 *
 * <p>Circuit des données :
 * Interface web / jeu
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.JoueurController}
 * {@literal ->} {@code JoueurService}
 * {@literal ->} {@link JoueurRepository}
 * {@literal ->} table {@code "Joueur"} (Supabase)
 * {@literal ->} retour en {@link JoueurResponse}.
 */
@Service
public class JoueurService {

    private final JoueurRepository joueurRepository;

    public JoueurService(JoueurRepository joueurRepository) {
        this.joueurRepository = joueurRepository;
    }

    /** Transforme une entité {@link Joueur} en objet public sans données confidentielles. */
    private JoueurResponse toResponse(Joueur joueur) {
        return new JoueurResponse(
                joueur.getIdJoueur(),
                joueur.getNomJoueur(),
                joueur.getPorteMonnaie(),
                joueur.getRecordArcade()
        );
    }

    /** Récupère tous les joueurs enregistrés en base et les convertit en profils publics. */
    public List<JoueurResponse> getAllJoueurs() {
        ArrayList<JoueurResponse> listeJoueurResponse = new ArrayList<>();

        for (Joueur joueur : joueurRepository.findAll()) {
            listeJoueurResponse.add(toResponse(joueur));
        }
        return listeJoueurResponse;
    }

    /** Recherche un joueur par son identifiant ou renvoie une erreur 404 s'il n'existe pas. */
    public JoueurResponse getJoueurById(Long id) {
        return toResponse(
                joueurRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable"))
        );
    }
}
