package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;

import java.awt.*;
import java.io.*;

/**
 * Classe principale du projet.
 * On peut lancer le programme en donnant 2 arguments :
 * 1. Le chemin du fichier du livre.
 * 2. Ce qu’on veut faire : soit "viz" pour voir le graphe, soit "analyse" ou "combat".
 */
public class Main {

    public static void main(String[] args) throws IOException {

        String filePath = args[0];
        String mode = args[1];

        TxtParser parser = new TxtParser(filePath);
        Graph graph = parser.parse();


        // mode visualisation
        if (mode.equalsIgnoreCase("visualisation")) {
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            Dimension screenSize = toolkit.getScreenSize();
            double width = screenSize.getWidth() - 80;
            double height = screenSize.getHeight() - 80;

            try {
                Fruchterman fruchterman = new Fruchterman(width, height, graph, 10000, 0.997);
                new Windows(fruchterman);
                fruchterman.applicationFruchterman();
            } catch (Exception e) {
                System.out.println("Erreur dans la visualisation : " + e.getMessage());
            }
        }
        // mode analyse. 

        
    }
}
