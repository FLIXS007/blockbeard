package fr.iutlyon1.krakenbyte.blockbeard_backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Contrôleur web chargé de la redirection automatique à la racine du site ({@code "/"}).
 *
 * <p>Circuit des données :
 * Navigateur ouvrant {@code http://localhost:8080/} (ou l'adresse publique Render)
 * {@literal ->} {@code AccueilWebController}
 * {@literal ->} redirection HTTP vers {@code pageconnexion.html}.
 *
 * <p>On utilise {@code @Controller} (et non {@code @RestController}) car Spring doit
 * interpréter {@code "redirect:..."} comme une vraie redirection HTTP et non comme du texte brut.
 */
@Controller
public class AccueilWebController {

    /** Redirige tout visiteur arrivant sur la racine du serveur vers la page de connexion. */
    @GetMapping("/")
    public String redirigerVersConnexion() {
        return "redirect:/pageconnexion.html";
    }
}
