# Nombre mystère (Java)

Projet réalisé par **Thibaud Elsen** (EPF, 2A) pour le TP *Utiliser GitHub pour gérer et suivre un projet informatique* (CN3, 2026).

## Contexte

Ce TP a pour but d'apprendre à suivre l'évolution d'un projet avec Git et GitHub : un dépôt, des commits réguliers à chaque étape, une documentation et une version finale figée par un tag.

Le projet support est un petit jeu en **Java** : l'ordinateur tire un nombre entier au hasard et le joueur doit le retrouver grâce aux indices « plus » et « moins ».

## Objectifs

- Écrire un programme Java complet (variables, conditions, boucles, nombre aléatoire, méthodes).
- Le construire **par étapes**, avec un commit par étape.
- Contrôler les saisies du joueur pour que le programme ne puisse pas être mis en défaut.
- Documenter le projet et livrer une version fonctionnelle figée (tag `v1.0`).

## Fonctionnalités réalisées

- Choix du niveau de difficulté :

  | Niveau | Intervalle | Essais autorisés |
  |---|---|---|
  | 1 – facile | 1 à 50 | 8 |
  | 2 – moyen | 1 à 100 | 10 |
  | 3 – difficile | 1 à 500 | 12 |

- Tirage aléatoire du nombre mystère (`java.util.Random`).
- Indices « C'est plus ! » / « C'est moins ! » après chaque proposition.
- Affichage du nombre d'essais restants.
- Contrôle des saisies : un texte, un nombre décimal ou un nombre hors de l'intervalle est refusé et **ne compte pas** comme un essai. Le niveau est redemandé tant qu'il ne vaut pas 1, 2 ou 3.
- Fin de partie : message de victoire avec le nombre d'essais utilisés, ou message de défaite qui révèle le nombre mystère.

## Technologies utilisées

- **Java** (JDK 17 ou plus récent), environnement **NetBeans**.
- **Git** pour la gestion de versions.
- **GitHub** pour l'hébergement du dépôt, l'historique des commits et la release.

## Organisation du dépôt

```
nombre-mystere/
├── src/
│   └── nombremystere/
│       └── NombreMystere.java   ← programme (main, jouerPartie, lireEntier)
└── README.md
```

## Ouvrir et exécuter le programme

### Avec NetBeans
1. Télécharger le dépôt : bouton **Code → Download ZIP** sur GitHub (puis dézipper), ou
   ```bash
   git clone https://github.com/thib5555/nombre-mystere.git
   ```
2. Dans NetBeans : **File → New Project → Java with Ant → Java Project with Existing Sources**.
3. **Project Folder** : le dossier `nombre-mystere`. À l'écran suivant, **Add Folder…** et choisir le dossier `src`. Cliquer sur **Finish**.
4. **Run → Run Project** (F6), classe principale `nombremystere.NombreMystere`.
5. Jouer dans la fenêtre **Output** : taper le niveau, puis les propositions, en validant chaque saisie avec Entrée.

### Sans NetBeans (terminal)
```bash
cd nombre-mystere
javac -d build src/nombremystere/NombreMystere.java
java -cp build nombremystere.NombreMystere
```

## Historique du développement

| Étape | Contenu |
|---|---|
| 1 | Tirage du nombre et une seule proposition |
| 2 | Boucle de jeu avec indices plus / moins |
| 3 | Compteur d'essais |
| 4 | Contrôle des saisies (méthode `lireEntier`) |
| 5 | Niveaux de difficulté et nombre d'essais limité (méthode `jouerPartie`) |

La version rendue correspond au tag **`v1.0`** : <https://github.com/thib5555/nombre-mystere/tree/v1.0>
