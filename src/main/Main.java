package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;

import java.io.IOException;
import java.util.*;

import java.awt.*;


/**
 * Main est point d'entrée du logiciel, elle permet de le lancer.
 */
public class Main {
    public static void main(String [] args) throws IOException {

        String path1 = "books/df-06-le-labyrinthe-de-la-mort.txt";
        //String path2 = "books/df-34-le-voleur-d-ames.txt";
        //String path3 = "books/fichiertest.txt";
        //String path4 = "books/aventure-ambigue.txt";

        TxtParser parsingLdveh = new TxtParser(path1);
        Graph ourGraph = parsingLdveh.parsing();
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        double screenWidth = screenSize.width-30;
        double screenHeight = screenSize.height-80;
        


        for(Map.Entry<Integer, Node> eachPairKV : ourGraph.getAllNode().entrySet()){
            System.out.println("Node : "+eachPairKV.getKey());
            System.out.println("******");
            System.out.println("Description : "+eachPairKV.getValue().getText());
            System.out.println("****************");
            System.out.println("Edges : "+eachPairKV.getValue().getEdges());
        }

        try {
            Fruchterman applyFruchterman = new Fruchterman(screenWidth, screenHeight, ourGraph, 500000000, 0.03); 
            new Windows(applyFruchterman);
            applyFruchterman.applicationFruchterman();
            
        } catch (Exception e) {
            System.out.println("une exception s'est levée : " +e.getMessage()); 
        }

    }
}
