# Analyseur de Livres Dont Vous Êtes le Héros

Ce logiciel vous permet de visualiser et d'analyser graphiquement la structure des "Livres Dont Vous Êtes le Héros" (LDVEH). Il transforme le contenu textuel du livre en un graphe interactif, où chaque paragraphe devient un nœud et chaque choix du lecteur devient une arête.

## Fonctionnalités

- **Parsage de fichiers texte** : Transforme automatiquement le contenu d'un LDVEH au format texte en un graphe structuré
- **Visualisation de graphe** : Affiche le graphe de manière interactive en utilisant l'algorithme de placement de Fruchterman-Reingold
- **Navigation et exploration** : Zoomer, déplacer et explorer le graphe visuellement
- **Analyse du graphe** : Identifie automatiquement différents types de nœuds (combats, tests de chance, objets, etc.)
- **Affichage du contenu** : Permet de consulter le contenu textuel de chaque paragraphe en cliquant sur son nœud

## Installation

### Prérequis

- Java JDK 8 ou supérieur
- Apache Commons Math 3 (pour la manipulation des vecteurs)


### Compilation
1. Placez-vous dans le répertoire analyseur-ldveh :


cd analyseur-ldveh

2. Compilez le projet :


ant compile


## Utilisation

## Obtenir de l'aide
Pour afficher les options disponibles et les modes d'utilisation :


ant help

Cela affichera l'aide suivante :

========================================================
Vous devez fournir un fichier et un mode d'exécution.
Exemple d'utilisation :
        ant run -Dfile=books/votre-livre.txt -Dmode=votreMode
Livres Disponibles :
  * le-labyrinthe-de-la-mort
  * le-voleur-d-ames
Modes possibles :
   analyse        :  pour lancer les analyses.
   visualisation  :  pour voir le graphe.
   jeux           :  pour jouer
========================================================

## Lancement de l'application
Pour exécuter l'application avec un livre et un mode spécifiques :


ant run -Dfile=books/votre-livre.txt -Dmode=votreMode

Où :

* votre-livre doit être remplacé par l'un des livres disponibles (ex: le-labyrinthe-de-la-mort ou le-voleur-d-ames)
* votreMode doit être l'un des modes suivants :

 * analyse : pour lancer les analyses sur le livre
 * visualisation : pour voir le graphe du livre
 * jeux : pour jouer au livre de façon interactive


### Interface graphique

- **Zoom** : Utilisez la molette de la souris pour zoomer/dézoomer
- **Déplacement** : Cliquez et faites glisser pour déplacer la vue
- **Information** : Cliquez sur un nœud pour afficher son contenu textuel


## Contribution

Les contributions sont les bienvenues ! N'hésitez pas à nous envoyez des mails.

## Auteurs

- Bright Gle : donne-bright-komi.gle@etu.unicaen.fr
- Ilyass Boukho : ilyass.boukho@etu.unicaen.fr
- Zakiath Toukourou : zakiath-morenike.toukourou@etu.unicaen.fr