package main; 

import graphes.Graph;
import graphes.Node;
import parse.Parser;

import java.util.*;
import java.io.IOException;

/**
 * la classe MainLauncher est la classe de lancement principale de notre logiciel
 * a l'interieur de cette classe, on charge un livre en donnant le chemin relatif ou absolu et elle nous affiche les noeuds avec leur lien.
 * 
 * @author Donne bright komi Gle
 */
public class MainLauncher{

    public static void main (String[] args){

        try{
            Graph launchGraph = Parser.ParserFile("/home/gle241/Documents/unicaen/l2Info/conceptionLogicielle/analyseur-de-ldveh/books/df-06-le-labyrinthe-de-la-mort.txt");

            for(Map.Entry<Integer, Node> entry : launchGraph.getNodes().entrySet() ){
                System.out.println("Nodes : " +entry.getKey());
                System.out.println(entry.getValue().getDescription());
                System.out.println("edges : " +entry.getKey() +" " +entry.getValue().getEdges());
                System.out.println("**************************************************************************");
            }
        }catch(IOException e){
            System.out.println("Erreur lors du chargement " +e.getMessage()); 
        }

    }
}