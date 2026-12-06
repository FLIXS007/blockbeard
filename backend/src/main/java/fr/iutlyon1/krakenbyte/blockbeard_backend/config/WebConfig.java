package fr.iutlyon1.krakenbyte.blockbeard_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Configuration globale du serveur web Spring Boot :
 * règles CORS, mise à disposition des pages de l'interface web et chiffrement des mots de passe.
 *
 * <p>Intérêt pour l'évolutivité :
 * <ul>
 *   <li>Centralise l'autorisation CORS pour toutes les routes {@code /api/**} à un seul endroit
 *   (configurable sans recompiler grâce à la propriété {@code app.cors.allowed-origins}).</li>
 *   <li>Sert automatiquement les fichiers {@code *.html}, {@code /src/**} et {@code /public/**}
 *   depuis la racine du projet en local (sans exposer les fichiers sensibles comme {@code backend/}
 *   ou {@code .git/}), tout en utilisant {@code classpath:/static/} en ligne via Docker.</li>
 *   <li>Déclare un unique composant {@link BCryptPasswordEncoder} injecté dans
 *   {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.AuthService}.</li>
 * </ul>
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /** Origines autorisées à interroger l'API (par défaut {@code "*"}, modifiable via variable d'environnement). */
    @Value("${app.cors.allowed-origins:*}")
    private String[] originesAutorisees;

    /** Autorise les appels HTTP depuis l'interface web et le jeu sur toutes les routes {@code /api/**}. */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(originesAutorisees)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }

    /**
     * Expose les pages HTML, scripts JavaScript, feuilles CSS et ressources visuelles de l'interface web.
     * Utilise des chemins absolus normalisés ({@code file:///...}) afin d'éviter les erreurs 404
     * liées aux chemins relatifs ({@code file:../}) sous Windows avec Spring Boot 4.
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path dossierInterfaceWeb = trouverDossierInterfaceWeb();
        if (dossierInterfaceWeb == null) {
            return;
        }

        String uriRacine = versUriDossier(dossierInterfaceWeb);
        String uriSrc = versUriDossier(dossierInterfaceWeb.resolve("src"));
        String uriPublic = versUriDossier(dossierInterfaceWeb.resolve("public"));

        registry.addResourceHandler("/*.html")
                .addResourceLocations("classpath:/static/", uriRacine);
        registry.addResourceHandler("/src/**")
                .addResourceLocations("classpath:/static/src/", uriSrc);
        registry.addResourceHandler("/public/**")
                .addResourceLocations("classpath:/static/public/", uriPublic);
    }

    /** Recherche la racine du projet (dossier courant ou dossier parent si lancé depuis {@code backend/}). */
    private Path trouverDossierInterfaceWeb() {
        Path courant = Path.of("").toAbsolutePath().normalize();
        if (Files.exists(courant.resolve("pageconnexion.html"))) {
            return courant;
        }
        Path parent = courant.getParent();
        if (parent != null && Files.exists(parent.resolve("pageconnexion.html"))) {
            return parent;
        }
        return null;
    }

    /** Convertit un dossier en adresse {@code file:///.../} terminée par une barre oblique. */
    private String versUriDossier(Path dossier) {
        String uri = dossier.toAbsolutePath().normalize().toUri().toString();
        return uri.endsWith("/") ? uri : uri + "/";
    }

    /** Fournit l'encodeur BCrypt partagé pour chiffrer et vérifier les mots de passe. */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
