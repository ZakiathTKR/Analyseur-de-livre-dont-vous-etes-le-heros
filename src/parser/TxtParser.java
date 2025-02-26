package parser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import graphes.Graph;
import model.Node;
import model.Edge;
/**
 * La classe TxTParser permet de construire un graphe
 * à partir du parsing d'un livre sous format txt.
 * @param filePath, de type chaine de caractères. chemin du fichier à parser.
 * @requires filePath != null && filePath.isEmpty == false
 * @ensures this.filePath = filePath
 * @author Donne Bright Komi Gle
 */
public class TxtParser {

    private String filePath;

    public TxtParser(String filePath){
        this.filePath = filePath; 
    }



    private class Paragraph{
        /**
         * Paragraph est une classe intermediaire permettant de stocker temporairement,
         * l'id et le contenu d'un paragraphe avant de les transformer en un Node. 
         * 
         * @param id, l'identifiant du paragraphe.
         * @param content, tout le contenu du paragraphe. 
         * @requires id > 0 
         * @requires content != null
         * @ensures this.id = id && this.content.equals(content) == true
         */
        int id; 
        String content; 

        public Paragraph (int id, String content){
            this.id = id; 
            this.content = content; 
        }
    }

    String regexpParagraph = "^\\d+$";
    String regexpRdvAu = "Rendez-vous au\\s+(\\d+)";



    private List<Paragraph> findParagraph (){
        /**
         * findParagraph est une méthode qui rassemble les lignes en paragraphe.
         * Description : un paragraphe est un ensemble de texte commencant par un numero sur une ligne
         * et se terminant juste avant un autre numero seul sur une ligne.
         * 
         * @requires filePath != null && filePath.isEmpty == false
         * @ensures listOfParagraph == la liste de tous les paragraphes.
         */

        List<Paragraph> listOfParagraphs = new ArrayList<>();
        try {
            BufferedReader buffer = new BufferedReader(new FileReader(filePath));
            String theLine;

            // buffer.readLine lit chaque ligne du fichier jusqu'à ce qu'il n'y ait plus rien à lire.
            while((theLine = buffer.readLine())!= null ){
                theLine = theLine.trim();
                if(theLine.isEmpty()){
                    continue;
                }
                if(theLine.matches(regexpParagraph) == false){
                    continue;
                }
                int numberMatch = Integer.parseInt(theLine);
                StringBuilder sb = new StringBuilder();
                buffer.mark(500); // marquage de la position pour pouvoir revenir juste après.

                while ((theLine = buffer.readLine()) != null){
                    if (theLine.matches(regexpParagraph) == true){
                        buffer.reset();
                        break;
                    }
                    sb.append(theLine).append("\n");
                    buffer.mark(500);
                }

                String text = sb.toString().trim();
                listOfParagraphs.add(new Paragraph(numberMatch, text));
            }
            
        } catch (Exception e) {
            System.out.println("Erreur : " +e.getMessage());
        }
         return listOfParagraphs;
    }


    private void findEdge(Node nodeBook, Map<Integer, Node> mapNode, Graph graphBook){
        /**
         * findEdge est la methode qui permet de detecter les arêtes du livre et les ajoutes au graphe.
         * @ensures, toutes les arêtes seront créées.
         */
        Pattern patternRdvAu = Pattern.compile(regexpRdvAu, Pattern.CASE_INSENSITIVE);
        Matcher matcherRdvAu = patternRdvAu.matcher(nodeBook.getText());

        while (matcherRdvAu.find() == true){ // tant qu'une correspondance avec le matcher est trouvée.
            int targetNodeId = Integer.parseInt(matcherRdvAu.group(1));
            if(mapNode.containsKey(targetNodeId) == false){
                Node newNode = new Node(targetNodeId, " ");
                mapNode.put(targetNodeId, newNode);
                graphBook.addNode(newNode);
            }
            Node targetNode = mapNode.get(targetNodeId);

            // on créé une nouvelle arête et l'ajoute au graphe
            Edge newEdge = new Edge(nodeBook, targetNode);
            nodeBook.addEdge(newEdge);
        }
    }

    public Graph parsing (){
        /**
         * parsing est la méthode chargé de parser complètement le LDVEH.
         * 
         * @requires filepath, soit valide.
         * @ensures le graph contiendra, tous les noeuds et les aretes.
         * @return theGraph.
         */
        Graph theGraph = new Graph();
        Map<Integer, Node> nodeMap = new HashMap<>();

        // on lit les paragraphes
        List<Paragraph> paragraphs = findParagraph();

        // on crée les noeuds à partir du pargraphe lu et on les ajoute au graph.
        for (Paragraph pgr : paragraphs) {
            Node node1 = new Node(pgr.id , pgr.content);
            nodeMap.put(node1.getId(), node1);
            theGraph.addNode(node1);
        }

        // on crée les arêtes.
        for (Node nd : nodeMap.values()) {
            findEdge(nd, nodeMap, theGraph);
        }

        return theGraph;

    }
   
}
