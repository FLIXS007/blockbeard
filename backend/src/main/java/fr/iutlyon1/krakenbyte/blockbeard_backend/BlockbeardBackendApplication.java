package fr.iutlyon1.krakenbyte.blockbeard_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal du serveur Spring Boot de BlockBeard.
 *
 * <p>Architecture générale et circuit des données :
 * Interface web (HTML / JavaScript) ou cœur du jeu
 * {@literal ->} Contrôleurs (couche {@code controller}, réception des requêtes HTTP)
 * {@literal ->} Objets d'échange (couche {@code dto}, données entrantes et sortantes en JSON)
 * {@literal ->} Services (couche {@code service}, règles métier et vérifications)
 * {@literal ->} Dépôts (couche {@code repository}, requêtes vers la base de données)
 * {@literal ->} Modèles (couche {@code model}, représentation des tables Supabase)
 * {@literal ->} Base de données PostgreSQL (Supabase).
 */
@SpringBootApplication
public class BlockbeardBackendApplication {

	/**
	 * Démarre le serveur web intégré et charge automatiquement tous les composants
	 * (contrôleurs, services, dépôts et entités JPA) présents dans ce paquetage.
	 */
	public static void main(String[] args) {
		SpringApplication.run(BlockbeardBackendApplication.class, args);
	}

}
