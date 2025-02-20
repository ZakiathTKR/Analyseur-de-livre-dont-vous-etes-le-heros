package parser;

import graphes.Graph;
import model.Node;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Parser {

/*
    public static Graph parseFile(String filePath) throws IOException{

        Graph instanceGraph = new Graph();

        Pattern patternNumber  = Pattern.compile("^\\s*(\\d+)\\s*$");  // cette ligne nous permet de detecter les lignes qui contiennent uniqument que des numeros, le numeros des paragraphes. 
        Pattern patternEdge = Pattern.compile ("rendez-vous au (\\d+)" ,  Pattern.CASE_INSENSITIVE); 

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String row; 
            StringBuilder textParagraphBuild = new StringBuilder(); 
            int currentId = -1; 

            while ((row = reader.readLine()) != null){
                Matcher matcherNumber = patternNumber.matcher(row); // pour verifier si la ligne lue est un numero.

                if (matcherNumber.matches()){
                    // ici, si un paragraphe etait en cours, on le sauve et on l'ajoute a la liste des noeuds.      
                    if (currentId != -1){
                        Node node = new Node(currentId , textParagraphBuild.toString().trim());
                        instanceGraph.addNode(node); 
                    }
                    currentId = Integer.parseInt(matcherNumber.group(1));
                    textParagraphBuild.setLength(0); // nous reinitialisons le paragrahe a 0
                }
                else {
                    textParagraphBuild.append(row).append("\n");
                }
            }
                if (currentId != -1){
                    Node node = new Node(currentId , textParagraphBuild.toString().trim());
                    instanceGraph.addNode(node); 
                }
        } 

            for(Node node : instanceGraph.getNodes().values()){
                Matcher matcher = patternEdge.matcher(node.getDescription());
                // tant qu' on trouve un lien dans le texte (le paragraphe)

                while (matcher.find()){


                    int destinationNode = Integer.parseInt(matcher.group(1)); 
                    Edge edgeObject = new Edge(node.getId(), destinationNode); 
                    node.addEdge(edgeObject);

                    if (instanceGraph.getNodes().get(destinationNode) == null){
                    instanceGraph.addNode(new Node(destinationNode, ""));
                    }
                }

            }
        return instanceGraph;

    }*/
}