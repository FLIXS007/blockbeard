const API_BASE_URL = "http://localhost:8080/api";
const DELAI_REDIRECTION_MS = 200;
const DOSSIER_ASSETS_BOUTIQUE = "public/asset/Boutique";

const sonClic = new Audio("public/sound/menu-click.mp3");
const sonSurvol = new Audio("public/sound/menu-hover.mp3");
const sonAchat = new Audio("public/sound/get-item.mp3");
const sonErreur = new Audio("public/sound/error.mp3");

const SPRITES_ONGLETS = {
  arme: {
    normal: `${DOSSIER_ASSETS_BOUTIQUE}/btnArme.png`,
    choisi: `${DOSSIER_ASSETS_BOUTIQUE}/btnArmeChoisi.png`,
  },
  gadget: {
    normal: `${DOSSIER_ASSETS_BOUTIQUE}/btnGadget.png`,
    choisi: `${DOSSIER_ASSETS_BOUTIQUE}/btnGadgetChoisi.png`,
  },
  cosmetique: {
    normal: `${DOSSIER_ASSETS_BOUTIQUE}/btnSkin.png`,
    choisi: `${DOSSIER_ASSETS_BOUTIQUE}/btnSkinChoisi.png`,
  },
};

const SPRITE_DIAMANT = `${DOSSIER_ASSETS_BOUTIQUE}/Diamond.png`;
const SPRITES_RARETE = {
  rare: `${DOSSIER_ASSETS_BOUTIQUE}/Rare.png`,
  epique: `${DOSSIER_ASSETS_BOUTIQUE}/epique.png`,
  pirate: `${DOSSIER_ASSETS_BOUTIQUE}/Pirate.png`,
};

const VISUELS_EQUIPEMENTS = {
  epee: "public/asset/PlayerSword/20-Throw Sword/Throw Sword 01.png",
  lameBleue: `${DOSSIER_ASSETS_BOUTIQUE}/lameBleu.png`,
  lameRouge: `${DOSSIER_ASSETS_BOUTIQUE}/lameRouge.png`,
  massue: `${DOSSIER_ASSETS_BOUTIQUE}/Massue.png`,
  lance: `${DOSSIER_ASSETS_BOUTIQUE}/Lance.png`,
  grappin: `${DOSSIER_ASSETS_BOUTIQUE}/Grapin.png`,
  bottes: `${DOSSIER_ASSETS_BOUTIQUE}/bottefusse.png`,
  default: "public/asset/PlayerSword/Idle/Idle Sword 01.png",
};

const elSoldeJoueur = document.getElementById("solde-joueur");
const elMessageBoutique = document.getElementById("message-boutique");
const elGrilleCartes = document.getElementById("grille-cartes-boutique");
const boutonsOnglets = document.querySelectorAll(".onglet-boutique");
const boutonRetour = document.getElementById("btn-retour-accueil");

let sonAutorise = false;
let joueurBoutique = null;
let catalogueEquipements = [];
let inventaireJoueur = [];
let categorieActive = "arme";

/**
* L'autoplay ne fonctionne pas directement sur tout les navigateur
* donc des que le utilisateur interagit avec notre jeu on debloque les son
 */
function autoriserAudio() {
  sonAutorise = true;
  document.removeEventListener("pointerdown", autoriserAudio);
  document.removeEventListener("keydown", autoriserAudio);
}

async function jouerSon(audio) {
  if (!sonAutorise) {
    return;
  }

  try {
    audio.currentTime = 0;
    await audio.play();
  } catch (erreur) {
  }
}




/**
 * Normalise une chaîne pour comparer les types/noms.
 */
function normaliserTexte(texte) {
  if (!texte) {
    return "";
  }
  return String(texte)
    .toLowerCase()
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .trim();
}


function obtenirImageEquipement(nomEquipement) {
  const nom = normaliserTexte(nomEquipement);

  if (nom.includes("lame bleue")) {
    return VISUELS_EQUIPEMENTS.lameBleue;
  }
  if (nom.includes("lame rouge")) {
    return VISUELS_EQUIPEMENTS.lameRouge;
  }
  if (nom.includes("lance")) {
    return VISUELS_EQUIPEMENTS.lance;
  }
  if (nom.includes("massue")) {
    return VISUELS_EQUIPEMENTS.massue;
  }
  if (nom.includes("epee")) {
    return VISUELS_EQUIPEMENTS.epee;
  }
  if (nom.includes("grappin")) {
    return VISUELS_EQUIPEMENTS.grappin;
  }
  if (nom.includes("botte")) {
    return VISUELS_EQUIPEMENTS.bottes;
  }
  return VISUELS_EQUIPEMENTS.default;
}

function determinerRarete(prixGemmes) {
  if (prixGemmes >= 1000) {
    return {
      libelle: "PIRATE",
      classeCss: "rarete-pirate",
      sprite: SPRITES_RARETE.pirate,
    };
  }
  if (prixGemmes >= 500) {
    return {
      libelle: "EPIQUE",
      classeCss: "rarete-epique",
      sprite: SPRITES_RARETE.epique,
    };
  }
  return {
    libelle: "RARE",
    classeCss: "rarete-rare",
    sprite: SPRITES_RARETE.rare,
  };
}


function obtenirPrixGemmes(equipement) {
  if (equipement.prixEquipementGemmes != null) {
    return equipement.prixEquipementGemmes;
  }
  return 0;
}

async function actualiserProfilJoueur() {
  if (!joueurBoutique || !joueurBoutique.idJoueur) {
    return;
  }

  try {
    const reponse = await fetch(`${API_BASE_URL}/joueurs/${joueurBoutique.idJoueur}`);
    if (reponse.ok) {
      joueurBoutique = await reponse.json();
      localStorage.setItem("joueurConnecte", JSON.stringify(joueurBoutique));
    }
  } catch (erreur) {
    console.warn("Impossible d'actualiser le profil joueur :", erreur);
  }
}


async function chargerCatalogueEtInventaire() {
  const reponseCatalogue = await fetch(`${API_BASE_URL}/boutique/equipements`);
  if (!reponseCatalogue.ok) {
    throw new Error("Erreur lors du chargement du catalogue.");
  }
  catalogueEquipements = await reponseCatalogue.json();

  inventaireJoueur = [];

  if (joueurBoutique && joueurBoutique.idJoueur) {
    try {
      const reponseInventaire = await fetch(
        `${API_BASE_URL}/boutique/inventaire/${joueurBoutique.idJoueur}`
      );
      if (reponseInventaire.ok) {
        inventaireJoueur = await reponseInventaire.json();
      }
    } catch (erreur) {
      console.warn("Impossible de charger l'inventaire :", erreur);
    }
  }
}


async function acheterEquipement(idEquipement) {
  if (!joueurBoutique || !joueurBoutique.idJoueur) {
    elMessageBoutique.textContent = "Connecte-toi pour acheter un équipement !";
    jouerSon(sonErreur);
    return;
  }

  try {
    const reponse = await fetch(`${API_BASE_URL}/boutique/acheter`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        idJoueur: joueurBoutique.idJoueur,
        idEquipement: idEquipement,
      }),
    });

    if (!reponse.ok) {
      let erreurData = null;
      try {
       erreurData = await reponse.json();
      } catch (erreurJson) {
      }

      if (erreurData && erreurData.message) {
        elMessageBoutique.textContent = erreurData.message;
      } else {
        elMessageBoutique.textContent = "Solde de gemmes insuffisant pour cet achat.";
      }
      jouerSon(sonErreur);
      return;
    }

    jouerSon(sonAchat);
    elMessageBoutique.textContent = "Achat confirmé ! Équipement débloqué.";
    await actualiserProfilJoueur();
    await chargerCatalogueEtInventaire();
    afficherBoutique();
  } catch (erreur) {
    elMessageBoutique.textContent = "Serveur Spring Boot injoignable.";
    jouerSon(sonErreur);
  }
}

function mettreAJourSpritesOnglets() {
  for (let i = 0; i < boutonsOnglets.length; i++) {
    const onglet = boutonsOnglets[i];
    const cat = onglet.getAttribute("data-categorie");
    const imgOnglet = onglet.querySelector("img");
    const sprites = SPRITES_ONGLETS[cat];

    if (cat === categorieActive) {
      onglet.classList.add("actif");
      if (imgOnglet && sprites) {
        imgOnglet.src = sprites.choisi;
      }
    } else {
      onglet.classList.remove("actif");
      if (imgOnglet && sprites) {
        imgOnglet.src = sprites.normal;
      }
    }
  }
}

function estDejaPossede(idEquipement) {
  for (let i = 0; i < inventaireJoueur.length; i++) {
    const item = inventaireJoueur[i];
    if (item.idEquipement === idEquipement) {
      return true;
    }
    if (item.equipement && item.equipement.idEquipement === idEquipement) {
      return true;
    }
  }
  return false;
}


function viderGrilleCartes() {
  while (elGrilleCartes.firstChild) {
    elGrilleCartes.removeChild(elGrilleCartes.firstChild);
  }
}

/**
 * Met à jour le solde de gemmes, les onglets actifs et n'affiche que les articles
 * non encore possédés par le joueur dans la catégorie sélectionnée
 */
function afficherBoutique() {
  let soldeGemmes = 0;
  if (joueurBoutique && joueurBoutique.porteMonnaie != null) {
    soldeGemmes = joueurBoutique.porteMonnaie;
  }

  if (elSoldeJoueur) {
    elSoldeJoueur.textContent = soldeGemmes;
  }

  mettreAJourSpritesOnglets();

  const articlesDisponibles = catalogueEquipements.filter(function garderArticle(equip) {
    const prixGemmes = obtenirPrixGemmes(equip);
    const brutType = equip.typeEquipement;
    const type = normaliserTexte(brutType);

    if (estDejaPossede(equip.idEquipement)) {
      return false;
    }

    //l'onglet s'appelle gadget mais dans la BDD s'appelle outils
    if (categorieActive === "gadget") {
      return type.includes("outil");
    }

    return type.includes(categorieActive);
  });

  // Trie les articles du moins cher au plus cher
  articlesDisponibles.sort(function trierParPrix(a, b) {
    return obtenirPrixGemmes(a) - obtenirPrixGemmes(b);
  });

  viderGrilleCartes();

  if (articlesDisponibles.length === 0) {
    const messageVide = document.createElement("p");
    messageVide.style.gridColumn = "1 / -1";
    messageVide.style.textAlign = "center";
    messageVide.style.fontSize = "1.1rem";
    messageVide.textContent = "Tu possèdes déjà tous les articles de cette catégorie !";
    elGrilleCartes.appendChild(messageVide);
    return;
  }

  for (let i = 0; i < articlesDisponibles.length; i++) {
    const equipement = articlesDisponibles[i];
    const idEquip = equipement.idEquipement;
    const nomEquip = equipement.nomEquipement || equipement.nom || "Équipement";
    const descEquip = equipement.descriptionEquipement || equipement.description || "";
    const prixGemmes = obtenirPrixGemmes(equipement);
    const rarete = determinerRarete(prixGemmes);


    const carte = document.createElement("article");
    carte.className = "carte-article " + rarete.classeCss;

    const badgeImg = document.createElement("img");
    badgeImg.className = "badge-rarete-sprite";
    badgeImg.src = rarete.sprite;
    badgeImg.alt = rarete.libelle;
    carte.appendChild(badgeImg);

    // Zone centrale ou on met le nom ,l'image et la description
    const visuel = document.createElement("div");
    visuel.className = "visuel-article";

    const imgObjet = document.createElement("img");
    imgObjet.src = obtenirImageEquipement(nomEquip);
    imgObjet.alt = nomEquip;
    visuel.appendChild(imgObjet);

    const titreArticle = document.createElement("h2");
    titreArticle.className = "nom-article";
    titreArticle.textContent = nomEquip;
    visuel.appendChild(titreArticle);

    const paragrapheDesc = document.createElement("p");
    paragrapheDesc.className = "description-article";
    paragrapheDesc.textContent = descEquip;
    visuel.appendChild(paragrapheDesc);

    carte.appendChild(visuel);


    const pied = document.createElement("div");
    pied.className = "pied-article";

    const lignePrix = document.createElement("div");
    lignePrix.className = "ligne-prix";
    if (soldeGemmes < prixGemmes) {
      lignePrix.classList.add("insuffisant");
    }

    const iconeDiamant = document.createElement("img");
    iconeDiamant.src = SPRITE_DIAMANT;
    iconeDiamant.alt = "Gemmes";
    iconeDiamant.className = "icone-monnaie";
    lignePrix.appendChild(iconeDiamant);

    const textePrix = document.createElement("span");
    textePrix.textContent = prixGemmes;
    lignePrix.appendChild(textePrix);

    pied.appendChild(lignePrix);

    const boutonAction = document.createElement("button");
    boutonAction.type = "button";
    boutonAction.className = "bouton-action-carte";
    boutonAction.setAttribute("aria-label", "Acheter " + nomEquip);

    const imgBouton = document.createElement("img");
    imgBouton.src = DOSSIER_ASSETS_BOUTIQUE + "/btnAcheter.png";
    imgBouton.alt = "Acheter";
    boutonAction.appendChild(imgBouton);

    boutonAction.addEventListener("mouseenter", jouerSon(sonSurvol));
    boutonAction.addEventListener("click", function clicAcheter() {
      acheterEquipement(idEquip);
    });

    pied.appendChild(boutonAction);
    carte.appendChild(pied);
    elGrilleCartes.appendChild(carte);
  }
}



async function main() {
  joueurBoutique = verifierConnexionObligatoire();
  if (!joueurBoutique) {
    return;
  }

  document.addEventListener("pointerdown", autoriserAudio);
  document.addEventListener("keydown", autoriserAudio);

  for (let i = 0; i < boutonsOnglets.length; i++) {
    const onglet = boutonsOnglets[i];
    onglet.addEventListener("mouseenter", jouerSon(sonSurvol));
    onglet.addEventListener("click", function clicOnglet() {
      jouerSon(sonClic);
      if (elMessageBoutique) {
        elMessageBoutique.textContent = "";
      }
      categorieActive = onglet.getAttribute("data-categorie");
      afficherBoutique();
    });
  }

  if (boutonRetour) {
    boutonRetour.addEventListener("mouseenter", jouerSon(sonSurvol));
    boutonRetour.addEventListener("click", function clicRetour(event) {
      event.preventDefault();
      jouerSon(sonClic);
      setTimeout(function rediriger() {
        window.location.href = "accueil.html";
      }, DELAI_REDIRECTION_MS);
    });
  }

  if (elSoldeJoueur) {
    if (joueurBoutique.porteMonnaie != null) {
      elSoldeJoueur.textContent = joueurBoutique.porteMonnaie;
    } else {
      elSoldeJoueur.textContent = 0;
    }
  }

  try {
    await actualiserProfilJoueur();
    await chargerCatalogueEtInventaire();
    afficherBoutique();
  } catch (erreur) {
    console.error("Erreur boutique :", erreur);
    if (elMessageBoutique) {
      elMessageBoutique.textContent = "Impossible de joindre le serveur Spring Boot.";
    }
  }
}

main();