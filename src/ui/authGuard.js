function verifierConnexionObligatoire() {
  const brut = localStorage.getItem("joueurConnecte");
  if (!brut) {
    window.location.replace("pageconnexion.html");
    return null;
  }

  try {
    const joueur = JSON.parse(brut);
    if (!joueur || !joueur.idJoueur) {
      localStorage.removeItem("joueurConnecte");
      window.location.replace("pageconnexion.html");
      return null;
    }
    return joueur;
  } catch (erreur) {
    localStorage.removeItem("joueurConnecte");
    window.location.replace("pageconnexion.html");
    return null;
  }
}