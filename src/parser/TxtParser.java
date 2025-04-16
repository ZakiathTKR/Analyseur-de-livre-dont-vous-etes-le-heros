package parser;

import java.io.*;
import java.util.*;
import java.util.regex.*;

import model.*;

/**
 * La classe TxtParser réalise le parsage d'un fichier texte pour construire un graphe
 * en détectant les noeuds et les liens entre ces noeuds.
 * @author Bright Gle
 */
public class TxtParser {

    private String filePath;
    private String regexNode = "^\\d+$";
    private String regexEdge = "Rendez-vous au\\s+(\\d+)";

    /**
     * Constructeur prenant en argument le chemin d'un fichier au format txt afin de réaliser le parsage.
     *
     * @param filePath le chemin du fichier à parser, de type String.
     * @requires filePath soit de type String, non nulle et valide.
     * @ensures le chemin est bien initialisé.
     */
    public TxtParser(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Retourne l'expression régulière de type String utilisée pour detecter un noeud.
     * @return la chaîne de caractères regexNode.
     */
    public String getRegexNode(){
        return this.regexNode;
    }
    
    /**
     * Retourne l'expression régulière de type String utilisée pour detecter les aretes.
     * @return l'expression réguliere pour la detection des aretes.
     */
    public String getRegexEdge(){
        return this.regexEdge;
    }

    /**
     * modifie l'expression régulière pour la detection des noeuds.
     *
     * @param regexNode la nouvelle expression régulière à utiliser.
     * @requires regexNode != null
     * @ensures this.regexNode = regexNode
     */
    public void setRegexNode(String regexNode){
        this.regexNode = regexNode;
    }

    /**
     * modifie l'expression régulière pour la detection des aretes.
     *
     * @param regexEdge, de type String, la nouvelle expression régulière à utiliser.
     * @requires regexEdge != null
     * @ensures this.regexEdge = regexEdge
     */
    public void setRegexEdge(String regexEdge){
        this.regexEdge = regexEdge;
    }

    /**
     * Réalise le parsage du fichier texte pour construire le graphe à travers la détection
     * des noeuds et la création des liens entre ces noeuds.
     *
     * @return un Graph contenant l'ensemble des noeuds et arêtes.
     * @requires filePath != null
     * @ensures graph contient tous les noeuds ainsi que leurs aretes.
     */
    public Graph parse() {
        Graph graph = new Graph();

        // Map dans laquelle seront stockés les noeuds.
        Map<Integer, Node> nodeMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || !line.matches(regexNode)) {
                    continue;
                }
                int paragraphId = Integer.parseInt(line);
                StringBuilder contentBuilder = new StringBuilder();

                // Utilisation de mark et reset pour revenir en arrière dès qu'un nouvel identifiant est trouvé.
                reader.mark(1000); 
                while ((line = reader.readLine()) != null) {
                    if (line.matches(regexNode)) {
                        reader.reset();
                        break;
                    }
                    contentBuilder.append(line).append("\n");
                    reader.mark(1000);
                }
                String content = contentBuilder.toString().trim();
                Node node = new Node(paragraphId, content);
                nodeMap.put(paragraphId, node);
                graph.addNode(node);
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }

        for (Node node : nodeMap.values()) {
            Pattern pattern = Pattern.compile(regexEdge, Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(node.getText());
            
            while (matcher.find()) {
                int targetId = Integer.parseInt(matcher.group(1));
                Node targetNode;
                if (!nodeMap.containsKey(targetId)) {
                    targetNode = new Node(targetId, " ");
                    nodeMap.put(targetId, targetNode);
                    graph.addNode(targetNode);
                } else {
                    targetNode = nodeMap.get(targetId);
                }
                Edge edge = new Edge(node, targetNode);
                node.addEdge(edge);
            }
        }
        return graph;
    }
}
