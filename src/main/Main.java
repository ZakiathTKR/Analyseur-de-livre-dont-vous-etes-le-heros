package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;
import analysis.AnalyseLdveh;
import analysis.Monster;

import java.awt.*;
import java.io.*;
import java.util.List;
import java.util.Scanner;
import java.util.Map;

/**
 * Classe principale du projet
 */
public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        String filePath = args[0];
        String mode = args[1];

        TxtParser parser = new TxtParser(filePath);
        Graph graph = parser.parse();
          Toolkit toolkit = Toolkit.getDefaultToolkit();
            Dimension screenSize = toolkit.getScreenSize();
            double width = screenSize.getWidth() - 80;
            double height = screenSize.getHeight() - 80;
            
                AnalyseLdveh analyse = new AnalyseLdveh(graph);
            List<Integer> shortestPathVictory = analyse.shortestPathToVictory();
            List<Integer> fightNodes = analyse.getFightNodes();
            List<Integer> defeat = analyse.defeatNode();
            List<Monster> monsters = analyse.monsterInformations();
            List<Integer> luckyNodes = analyse.getLuckyNodes();
            List<Integer> habilityNodes = analyse.getHabilityNode();
            List<String> objects = analyse.getObjects();  
            List<Integer> objectsNode = analyse.getObjectsNode();
            List<Integer> choiceNode = analyse.getChoiceNodes();

        if (mode.equalsIgnoreCase("visualisation")) {   

            try {
                Fruchterman fruchterman = new Fruchterman(width, height, graph, 50, 0.997);
                new Windows(fruchterman);
                fruchterman.applicationFruchterman();
            } catch (Exception e) {
                System.out.println("Erreur dans la visualisation : " + e.getMessage());
            }
        }

        else if (mode.equalsIgnoreCase("analyse")) {
        

            System.out.println("\nChemin le plus court vers la victoire est :\n ");
            System.out.println(shortestPathVictory);

            
            System.out.println("\nles noeuds de defaite sont : \n "+defeat);
            int defeatNodeNumber = defeat.size();
            System.out.println("\nLe nombre de noeuds de défaite est de : "+ defeatNodeNumber +" noeuds");

           
           System.out.println("\nLes noeuds comportant des combats :\n " + fightNodes);
           System.out.println("\nLe nombre de noeuds comportant des combats est de : " +fightNodes.size()+ " noeuds");

           System.out.println("\nNoeuds où l'on doit tenter sa chance :");
           System.out.println(luckyNodes);

           System.out.println("\nNoeuds où l'on doit tester son habileté :");
           System.out.println(habilityNodes);


           System.out.println("\nNoeuds contenant des objets :");
           System.out.println(objectsNode);

           System.out.println("\nNoeuds contenant des choix de direction à faire par le lecteur  :");
           System.out.println(choiceNode);


           
            System.out.println("\nListe des monstres présents dans le jeu avec leur niveau d'habilité de d'endurance:");
            for (Monster monster : monsters) {
                System.out.println(" * " + monster);
            }
            System.out.println("\nNombre total de monstres rencontrés : " + monsters.size() + " monstres");

            System.out.println("\nListe des objets extraits du livre :");
            for (String object : objects) {
                System.out.println(" * " + object);
            }
        }
        else if (mode.equalsIgnoreCase("jeux")) {
            Scanner scanner = new Scanner(System.in);
            Map<Integer, Node> jeux = graph.getAllNode();
            
            
            int currentNodeId = 1;
            Node currentNode = jeux.get(currentNodeId);
            
            System.out.println("****************");
            System.out.println("Node : " + currentNodeId);
            System.out.println("Description : " + currentNode.getText());
            System.out.println("****************");
        
            
            Graph graph1 = new Graph();
            graph1.addNode(currentNode);
            
            while(true) {
                
                List<Edge> availableEdges = currentNode.getEdges();
                
                System.out.println("Entrez votre choix : ");
                String input = scanner.next();
                
                try {
                    int chosenNodeId = Integer.parseInt(input);
                    
                    
                    boolean validChoice = false;
                    for (Edge edge : availableEdges) {
                        if (edge.getDestinationNode().getId() == chosenNodeId) {
                            validChoice = true;
                            break;
                        }
                    }
                    
                    if (!validChoice) {
                        System.out.println("Choix invalide. Veuillez choisir parmi les options disponibles.");
                        System.out.println("Choix disponibles :");
                        for (Edge edge : availableEdges) {
                            System.out.println(" - " + edge.getDestinationNode().getId());
                        }
                        continue;
                    }
                    
                    
                    currentNodeId = chosenNodeId;
                    currentNode = jeux.get(currentNodeId);
                    
                    System.out.println("****************");
                    System.out.println("Node : " + currentNodeId);
                    System.out.println("Description : " + currentNode.getText());
                    System.out.println("****************");
                    
                    graph1.addNode(currentNode);
                    
                    
                    if (defeat.contains(currentNodeId)) {
                        System.out.println("Vous avez perdu :(\n");
                        break;
                    }
                    
                    if (currentNodeId == 400) {
                        System.out.println("Vous avez gagné :)\n");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer un nombre valide.");
                } catch (NullPointerException e) {
                    System.out.println("Noeud inexistant. Veuillez choisir un noeud valide.");
                }
            }
            
            scanner.close();

            
            System.out.println("Votre parcours s'affichera sous forme de graphe dans 3 secondes ");

            try{
                Thread.sleep(3000);
            } catch (InterruptedException e){
                System.out.println("Une exception s'est levée : " + e.getMessage()); 
            }


            
            try {
                Fruchterman applyFruchterman = new Fruchterman(width, height, graph1, 1, 0.1); 
                applyFruchterman.applicationFruchterman();
                new Windows(applyFruchterman);
            } catch (Exception e) {
                System.out.println("Une exception s'est levée : " + e.getMessage()); 
            }
        }else {
            System.out.println("Mode non reconnu. Utilisez 'visualisation' ou 'analyse' ou 'jeux'.");
        }

    }
}        
    
