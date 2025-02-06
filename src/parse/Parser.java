package parse; 

import graphes.Node;
import graphes.Graph;
import graphes.Edge;

import java.io.*; // cette bibliotheque nous permettra de gerer les entrees et sorties de notre fichier
import java.util.*; // Pour l'import des differents utilitaires
import java.util.regex.Matcher; // pour la recherche avec expressions regulieres
import java.util.regex.Pattern; // pour la defintion d'expression regulieres. 

public class Parser {

    /**
     * la classe Parser est la classe qui doit contenir la methode ParserFile qui nous permettra de 
     * parser un fichier afin de recuperer les elements dont nous avons besoin. 
     * 
     * @param filePath , qui est le chemin relatif ou absolue de notre livre
     * BufferedReader est cette classe qui nous permet de lire les ligne de notre fichier
     * @param reader stocke les lignes.
     * @param row est utilisé pour stocker les lignes que le BufferedReader aura lu. 
     * @param textParagraphBuilder nous permet de construire tout le texte contenu dans notre paragraphe. 
     * @param currentId pour pouvoir stocker l'identifiant du parametre courant 
     * on l'initialise a -1 quand il n'ya aucun paragraph. et un autre numero s'il s'yavait un paragraphe en cours
     * static parce qu'elle est propre a la classe Parser
     * pour les expressions regulieres : se referer à https://blog.paumard.org/cours/java-api/chap03-expression-regulieres-mise-en-oeuvre.html
     * 
     *
     * @author Donne bright komi Gle 
     */
    
    public static Graph ParserFile(String filePath) throws IOException{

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
                    /**
                    * ici, tant qu'on trouve un lien dans le paragraphe
                    * on recupere l'identifiant de destination du lien
                    * et si le noeud de destination  n'est pas dans le graph, on le cree avec un contenu vide
                    */
                    int destinationNode = Integer.parseInt(matcher.group(1)); 
                    Edge edgeObject = new Edge(node.getId(), destinationNode); 
                    node.addEdge(edgeObject);

                    if (instanceGraph.getNodes().get(destinationNode) == null){
                    instanceGraph.addNode(new Node(destinationNode, ""));
                    }
                }

            }
        return instanceGraph;

    }
}