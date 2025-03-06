package main;

import model.*;
import parser.TxtParser;
import vizualisation.*;

import java.io.IOException;
import java.util.Map;


/**
 * Main est point d'entrée du logiciel, elle permet de le lancer.
 */
public class Main {
    public static void main(String [] args) throws IOException {

        String path1 = "books/df-06-le-labyrinthe-de-la-mort.txt";
        //String path2 = "books/df-34-le-voleur-d-ames.txt";
        //String path3 = "books/fichiertest.txt";
        TxtParser parsingLdveh = new TxtParser(path1);
        Graph ourGraph = parsingLdveh.parsing();
        


        for(Map.Entry<Integer, Node> eachPairKV : ourGraph.getAllNode().entrySet()){
            System.out.println("Node : "+eachPairKV.getKey());
            System.out.println("******");
            System.out.println("Description : "+eachPairKV.getValue().getText());
            System.out.println("****************");
            System.out.println("Edges : "+eachPairKV.getValue().getEdges());
            System.out.println("**************************************************************************");

        }

        try {
            Fruchterman applyFruchterman = new Fruchterman(1100, 650, ourGraph, 1, 0.1); 
            applyFruchterman.applicationFruchterman();
            new Windows(applyFruchterman);
        } catch (Exception e) {
            System.out.println("une exception s'est levée : " +e.getMessage()); 
        }
        

        



        



    }
}
