# Jeu de la vie de Conway

Implémentation en Java, exécutable en ligne de commande, du [jeu de la vie de Conway](https://fr.wikipedia.org/wiki/Jeu_de_la_vie) : un automate cellulaire où chaque génération de cellules est calculée à partir de la précédente selon des règles simples de naissance, survie et mort.

## Règles du jeu

À chaque génération, pour chaque cellule :

- une cellule **vivante** avec 2 ou 3 voisines vivantes **survit**
- une cellule **vivante** avec moins de 2 ou plus de 3 voisines vivantes **meurt**
- une cellule **morte** avec exactement 3 voisines vivantes **naît**

La grille s'agrandit automatiquement dès qu'une cellule vivante atteint un bord, pour laisser le motif se développer librement.

## Prérequis

- JDK 17 ou supérieur

## Lancer le programme

Depuis la racine du projet :

```bash
javac -d out/production/Jeu-de-la-vie-de-Conway src/fr/diginamic/automates/*.java
java -cp out/production/Jeu-de-la-vie-de-Conway fr.diginamic.automates.JeuDeLaVie
```

Un menu s'affiche dans la console pour choisir une configuration de départ :

```
Choisissez une configuration :
1 - Clignotant
2 - Planeur
3 - Exemple
4 - Balise
5 - Bloc
6 - Crapaud
7 - Ruche
8 - Explorateur
9 - Quitter
```

La grille s'anime ensuite pendant 100 générations directement dans le terminal.

## Configurations

Les configurations de départ sont des fichiers texte situés dans `configurations/`, où chaque `X` représente une cellule vivante et chaque espace une cellule morte. Il est possible d'en ajouter de nouvelles en créant un fichier `.txt` sur le même modèle et en le référençant dans `JeuDeLaVie.java`.

## Structure du projet

```
src/fr/diginamic/automates/
├── JeuDeLaVie.java             # Point d'entrée : menu et boucle d'animation
├── Grille.java                 # Logique de la grille et des règles du jeu
└── LecteurConfiguration.java   # Lecture des fichiers de configuration
configurations/                 # Motifs de départ (clignotant, planeur, etc.)
```
