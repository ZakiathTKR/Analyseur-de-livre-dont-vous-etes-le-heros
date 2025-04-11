package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;
import analysis.AnalyseLdveh;
import analysis.Monster;

import java.awt.*;
import java.io.*;
import java.util.List;

/**
 * Classe principale du projet
 */
public class Main {

    public static void main(String[] args) throws IOException {

        String filePath = args[0];
        String mode = args[1];

        TxtParser parser = new TxtParser(filePath);
        Graph graph = parser.parse();

        if (mode.equalsIgnoreCase("visualisation")) {
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            Dimension screenSize = toolkit.getScreenSize();
            double width = screenSize.getWidth() - 80;
            double height = screenSize.getHeight() - 80;

            try {
                Fruchterman fruchterman = new Fruchterman(width, height, graph, 1500, 0.997);
                new Windows(fruchterman);
                fruchterman.applicationFruchterman();
            } catch (Exception e) {
                System.out.println("Erreur dans la visualisation : " + e.getMessage());
            }
        }

        else if (mode.equalsIgnoreCase("analyse")) {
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

    }
}
