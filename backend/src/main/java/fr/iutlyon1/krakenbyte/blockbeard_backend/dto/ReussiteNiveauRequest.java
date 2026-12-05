package fr.iutlyon1.krakenbyte.blockbeard_backend.dto;

/**
 * Objet d'échange (données entrantes) envoyé lorsqu'un joueur termine un niveau communautaire,
 * afin de mettre à jour le nombre de réussites et le temps moyen.
 *
 * <p>Circuit des données :
 * Jeu / interface web
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.controller.CommunautaireController#enregistrerReussite}
 * {@literal ->} {@link fr.iutlyon1.krakenbyte.blockbeard_backend.service.CommunautaireService#enregistrerReussite}.
 */
public record ReussiteNiveauRequest(Long tempsPartie) {
}
