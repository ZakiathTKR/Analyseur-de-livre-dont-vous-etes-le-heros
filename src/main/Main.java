package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;

import java.io.IOException;
import java.util.*;

import java.awt.*;


/**
 * Main est point d'entrée du programme.
 */
public class Main {
    public static void main(String [] args) throws IOException {

        String path1 = "books/df-06-le-labyrinthe-de-la-mort.txt";
        //String path2 = "books/df-34-le-voleur-d-ames.txt";
        //String path3 = "books/fichiertest.txt";
        //String path4 = "books/aventure-ambigue.txt";

        TxtParser parsingLdveh = new TxtParser(path1);
        Graph graph = parsingLdveh.parse();
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        double screenWidth = screenSize.width-80;
        double screenHeight = screenSize.height-80;
        


        for(Map.Entry<Integer, Node> entry : graph.getAllNode().entrySet()){
            System.out.println("Node : "+entry.getKey());
            System.out.println("******");
            System.out.println("Description : "+entry.getValue().getText());
            System.out.println("****************");
            System.out.println("Edges : "+entry.getValue().getEdges());
        }

        try {
            Fruchterman applyFruchterman = new Fruchterman(screenWidth, screenHeight, graph, 1500, 0.9999); 
            new Windows(applyFruchterman);
            applyFruchterman.applicationFruchterman();
            
        } catch (Exception e) {
            System.out.println("une exception s'est levée : " +e.getMessage()); 
        }

    }
}
