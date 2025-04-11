package analysis;

import model.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Classe regroupant les différentes analyses.
 */
public class AnalyseLdveh {
    private Graph graph;
    private final int startNodeId = 1;
    private final int victoryNodeId = 400;
    
    

    /**
     * Constructeur de la classe AnalyseLdveh
     * @param graph le graphe tirée du LDVEH
     */
    public AnalyseLdveh(Graph graph) {
        this.graph = graph;
    }

    /**
     * Methode permettant de calculer le chemin le plus court partant du noeud 1 jusqu'au noeud 400.
     * 
     * @return le chemin le plus court, une List d'int
     */
    public List<Integer> shortestPathToVictory() {
        List<Integer> thePath = new ArrayList<>(); // List d'entier devant servir à repertorier l'id des noeuds
        Map<Integer, Node> nodes = graph.getAllNode();
        Node startNode = nodes.get(startNodeId);
        Node victoryNode = nodes.get(victoryNodeId);

        if ((startNode != null) && (victoryNode != null)) {

            Queue<List<Integer>> file = new LinkedList<>();
            Set<Integer> visitedNode = new HashSet<>();

            file.add(List.of(startNodeId));

            while (!file.isEmpty()) {
                thePath = file.poll();
                int lastNodeId = thePath.get(thePath.size() - 1);

                if (lastNodeId == victoryNodeId) {
                    return thePath;
                }

                if (!visitedNode.contains(lastNodeId)) {
                    visitedNode.add(lastNodeId);
                    Node currentNode = nodes.get(lastNodeId);

                    for (Edge edge : currentNode.getEdges()) {
                        int neighborId = edge.getDestinationNode().getId();
                        if (!visitedNode.contains(neighborId)) {
                            List<Integer> newPath = new ArrayList<>(thePath);
                            newPath.add(neighborId);
                            file.add(newPath);
                        }
                    }
                }
            }
            return new ArrayList<>();
        } else {
            return thePath;
        }
    }

    /**
     * Méthode permettant de lister l'id des noeuds conduisant à une défaite 
     * @return la liste des noeud de defaite.
     */
    public List<Integer> defeatNode() {
        List<Integer> defeatIdNode = new ArrayList<>();

        for (Node node : graph.getAllNode().values()) {
            if (node.getId() == victoryNodeId) {
                continue;
            } else if (node.getEdges().isEmpty()) {
                defeatIdNode.add(node.getId());
            }
        }
        return defeatIdNode;
    }

    /**
     * Méthode permettant de compter le nombre de noeuds conduisant à une défaite
     * 
     * @return le nombre de noeuds conduisant à une défaite.
     */
    public int countDefeatNode() {
        int defeatNodeNumber = defeatNode().size();
        return defeatNodeNumber;
    }

    /**
     * Méthode permettant de trouver les noeuds hebergant des combats.
     * 
     * @return une liste d'entiers representant l'id des noeuds de combats
     */
    public List<Integer> getFightNodes() {
        List<Integer> fightNodes = new ArrayList<>();

        String regexCombat = "habileté\\s*:\\s*\\d+\\s+endurance\\s*:\\s*\\d+";
        Pattern pattern = Pattern.compile(regexCombat, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE); // utilisation du pattern unicode pour les lettres or alphabet français, comme les cedilles etc...

        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();

            String[] lines = content.split("\\r?\\n"); // pour l'analyse du texte ligne par ligne
            for (String line : lines) {
                Matcher matcher = pattern.matcher(line);
                if (matcher.find()) {
                    fightNodes.add(node.getId());
                    break;
                }
            }
        }
        return fightNodes;
    }

    /**
     * Methode permettant de recuperer les informations sur les differents monstres
     * du jeu
     * 
     * @return la liste des monstres
     */
    public List<Monster> monsterInformations() {
        List<Monster> monsters = new ArrayList<>();

        String regex = "(.*?)\\s+habileté\\s*:\\s*(\\d+)\\s+endurance\\s*:\\s*(\\d+)";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();
            String[] lines = content.split("\\r?\\n");

            for (String line : lines) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    String type = matcher.group(1).trim();
                    int habilete = Integer.parseInt(matcher.group(2));
                    int endurance = Integer.parseInt(matcher.group(3));
                    monsters.add(new Monster(type, habilete, endurance));
                }
            }
        }

        return monsters;
    }

    /**
     * Méthode permettant de retrouver des noeuds de chance.
     * 
     * @return les noeuds de chance
     */
    public List<Integer> getLuckyNodes() {
        List<Integer> luckyNodes = new ArrayList<>();

        String regexChance = "Tentez\\s*votre\\s*chance";
        Pattern pattern = Pattern.compile(regexChance, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();
            Matcher matcher = pattern.matcher(content);

            if (matcher.find()) {
                luckyNodes.add(node.getId());
            }
        }
        return luckyNodes;
    }

    /**
     * Méthode permettant de retrouver des noeuds d'habileté.
     * 
     * @return les noeuds d'habileté
     */
    public List<Integer> getHabilityNode() {
        List<Integer> habilityNodes = new ArrayList<>();

        String regexHability = "Testez\\s*votre\\s*Habileté";
        Pattern pattern = Pattern.compile(regexHability, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();
            Matcher matcher = pattern.matcher(content);

            if (matcher.find()) {
                habilityNodes.add(node.getId());
            }
        }
        return habilityNodes;
    }


    /**
     * Methode permettant d'extraire les objets présents dans les noeuds du livre.
     * 
     * @return la liste des objets extraits du livre
     */
    public List<String> getObjects() {
        List<String> objects = new ArrayList<>();
    
        String regexObjet = "Notez\\s+(un|une)\\s+([^\\.]+)\\.";
        Pattern pattern = Pattern.compile(regexObjet, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    
        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();
            Matcher matcher = pattern.matcher(content);
    
            while (matcher.find()) {
                String object = matcher.group(2).trim();
                objects.add(object);
            }
        }
        return objects;
    }
    

    /**
     * Methode permettant de récupérer les nœuds contenant des objets.
     * 
     * @return une liste des identifiants des nœuds qui contiennent des objets
     */
    public List<Integer> getObjectsNode() {
        List<Integer> nodesWithObjects = new ArrayList<>();
        
        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();

            if (content.contains("Notez un") || content.contains("Notez une")) {
                nodesWithObjects.add(node.getId());
            }
        }
        return nodesWithObjects;
    }


    /**
     * Methode permettant d'extraire les noeuds representants des choix.
     * 
     * @return la liste des noeuds de choix du livre
     */
    public List<Integer> getChoiceNodes() {
        List<Integer> choiceNodes = new ArrayList<>();
        String regexChoix = "\\(rendez-vous au \\d+\\)";
        Pattern pattern = Pattern.compile(regexChoix, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    
        for (Node node : graph.getAllNode().values()) {
            String content = node.getText();
            Matcher matcher = pattern.matcher(content);
            if (matcher.find()) {
                choiceNodes.add(node.getId());
            }
        }
        return choiceNodes;
    }
}
