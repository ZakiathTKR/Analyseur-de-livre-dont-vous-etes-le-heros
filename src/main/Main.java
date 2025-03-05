package main;

import graphes.Graph;
import model.Node;
import parser.TxtParser;


import java.io.IOException;
import java.util.Map;

public class Main {
    public static void main(String [] args) throws IOException {

        String path1 = "books/df-06-le-labyrinthe-de-la-mort.txt";
        //String path2 = "books/df-34-le-voleur-d-ames.txt";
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



    }
}
