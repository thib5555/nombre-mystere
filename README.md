# Nombre mystère

TP CN3 (GitHub) – Thibaud Elsen, EPF 2A

Petit jeu en Java : l'ordinateur choisit un nombre au hasard et il faut le deviner. Après chaque essai, le programme dit si c'est plus ou moins.

## Contexte et objectifs

Le but du TP était d'utiliser Git et GitHub pour suivre un projet : faire un commit à chaque étape, écrire un README et mettre un tag sur la version finale.

## Fonctionnalités

- 3 niveaux : 1 à 50 (8 essais), 1 à 100 (10 essais), 1 à 500 (12 essais)
- indices "C'est plus !" / "C'est moins !" et nombre d'essais restants
- si on tape une lettre, un décimal ou un nombre hors limites, le programme redemande sans compter l'essai
- message de fin (gagné avec le nombre d'essais, ou perdu avec la réponse)

## Technologies

Java, NetBeans, Git et GitHub.

## Lancer le programme

Avec NetBeans :
1. Télécharger le projet (Code > Download ZIP) et le dézipper
2. File > New Project > Java with Ant > Java Project with Existing Sources
3. Choisir le dossier du projet, puis ajouter le dossier `src`
4. Lancer avec F6 et jouer dans la fenêtre Output

En ligne de commande :
```
javac -d build src/nombremystere/NombreMystere.java
java -cp build nombremystere.NombreMystere
```

## Étapes

1. Tirage du nombre et une seule proposition
2. Boucle de jeu avec les indices
3. Compteur d'essais
4. Gestion des saisies invalides
5. Niveaux de difficulté et essais limités

Version rendue : tag `v1.0`
