# Analyseur de Livres Dont Vous Êtes le Héros

Ce logiciel vous permet de visualiser et d'analyser la structure des "Livres Dont Vous Êtes le Héros" (LDVEH). Il transforme le contenu textuel du livre en un graphe interactif, où chaque paragraphe devient un nœud et chaque choix du lecteur devient une arête.

## Fonctionnalités

- **Parsage de fichiers texte** : Transforme automatiquement le contenu d'un LDVEH au format texte en un graphe structuré.
- **Visualisation de graphe** : Affiche le graphe de manière interactive en utilisant l'algorithme de placement de Fruchterman-Reingold
- **Navigation et exploration** : Zoomer, déplacer et explorer le graphe visuellement
- **Analyse du graphe** : Identifie automatiquement différents types de nœuds (combats, tests de chance, objets, etc.)
- **Affichage du contenu** : Permet de consulter le contenu textuel de chaque paragraphe en cliquant sur son nœud.

## Installation

### Prérequis

- Java JDK 8 ou supérieur

### Compilation
1. sur votre terminal, Placez-vous dans le répertoire analyseur-de-ldveh : avec la commande cd  analyseur-de-ldveh

2. Compilez le projet avec : ant compile


## Utilisation

## Obtenir de l'aide
Pour afficher les options disponibles et les modes d'utilisation : ant help

Cela affichera l'aide suivante :

========================================================
Vous devez fournir un fichier et un mode d'exécution.
Exemple d'utilisation :
        ant run -Dfile=books/votre-livre.txt -Dmode=votreMode
Livres Disponibles :
  le-labyrinthe-de-la-mort 
  et 
  le-voleur-d-ames
Modes possibles :
   analyse        :  pour lancer les analyses.
   visualisation  :  pour voir le graphe.
   jeu            :  pour jouer
========================================================

## Lancement de l'application
Pour exécuter l'application avec un livre et un mode spécifiques:
* placer vous dans le répertoire analyseur-de-ldveh et executer la commande : 
ant run -Dfile=books/votre-livre.txt -Dmode=votreMode

* Vous pouvez également lancer le jeu depuis le répertoire lib en executant la commande suivante : 
  * java -jar analyseur-de-ldveh.jar ../books/votre-livre.txt votreMode


Où :

* votre-livre doit être remplacé par l'un des livres disponibles (ex: le-labyrinthe-de-la-mort ou le-voleur-d-ames)
* votreMode doit être l'un des modes suivants :

 * analyse       : pour lancer les analyses sur le livre
 * visualisation : pour voir le graphe du livre
 * jeu           : pour jouer au livre de façon interactive




### Interface graphique

- **Zoom** : Utilisez la molette de la souris pour zoomer/dézoomer
- **Déplacement** : Cliquez et faites glisser pour déplacer la vue
- **Information** : Cliquez sur un nœud pour afficher son contenu textuel

## Documentation
Afin de voir la documentation java des classes, rendez-vous dans le repertoire doc et cliquez sur index.html
Une page Web sera ouverte et vous donnera la possibilité de consulter la java documentation.

## Contributions

Les contributions sont les bienvenues ! N'hésitez pas à nous envoyez des mails.

## Auteurs

- Bright Gle : donne-bright-komi.gle@etu.unicaen.fr
- Ilyass Boukho : ilyass.boukho@etu.unicaen.fr
- Zakiath Toukourou : zakiath-morenike.toukourou@etu.unicaen.fr